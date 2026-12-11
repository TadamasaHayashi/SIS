import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class School {

	List<Student> students = new ArrayList<>();
	SearchEngine search = new SearchEngine();

	public School() {
	}

	public void fillStudents(ArrayList<Student> s) {
		this.students = s;
	}

	public School(ArrayList<Student> s) {
		this.students = s;
	}

	public List<Student> getStudentList() {
		return students;
	}

	public void addStudent(Student newStudent) {
		students.add(newStudent);
	}

	public void removeStudent(String name) {
		this.students = students.stream().filter(s -> !(s.getFirstName() + " " + s.getLastName()).equals(name)).collect(Collectors.toList());
	}

	public void sort() {
		int answer = 0;
		try (Scanner userInput = new Scanner(System.in)) {
			System.out.println("How would you like to sort?");
			System.out.println(" 1) By name");
			System.out.println(" 2) By GPA");
			System.out.println(" 3) By Period");
			while (answer != 1 && answer != 2 && answer != 3) {
				try {
					answer = userInput.nextInt();
					if (answer > 3 || answer < 1) {
						System.out.println("Needs to be 1, 2, or 3");
						userInput.next();
					}
				} catch (Exception e) {
					System.out.println("Needs to be 1, 2, or 3");
					userInput.next();
				}
			}

			switch (answer) {
				case 1: {
					answer = 0;
					System.out.println("Would you like it by:");
					System.out.println(" 1) Last Name");
					System.out.println(" 2) First Name");
					while (answer != 1 && answer != 2) {
						try {
							answer = userInput.nextInt();
							if (answer > 2 || answer < 1) {
								System.out.println("Needs to be 1 or 2");
								userInput.next();
							}
						} catch (Exception e) {
							System.out.println("Needs to be 1 or 2");
							userInput.next();
						}
					}
					switch (answer) {
						case 1: {
							sortByLastName();
							break;
						}
						case 2: {
							sortByFirstName();
							break;
						}
					}
					break;
				}

				case 2: {
					answer = 0;
					System.out.println("How would you like to sort the GPA");
					System.out.println(" 1) Lowest to Highest");
					System.out.println(" 2) Highest to Lowest");
					while (answer > 2 || answer < 1) {
						try {
							answer = userInput.nextInt();
							if (answer > 2 || answer < 1) {
								System.out.println("Needs to be either 1 or 2");
								userInput.next();

							}
						} catch (Exception e) {
							System.out.println("Needs to be either 1 or 2");
							userInput.next();
						}
					}

					sortByGPA(answer);
					break;
				}
				case 3: {
					System.out.println("Would you like to sort by class period or period number?\n 1) Class period\n 2) Period number");
					int choice = 0;
					try (Scanner choiceInput = new Scanner(System.in)) {
						while (choice != 1 && choice != 2) {
							try {
								choice = choiceInput.nextInt();
								if(choice != 1 && choice != 2) {
									System.out.println("Please Reinput");
								}
							} 
							catch (Exception e) {
								System.out.println("Please Reinput");
							}
						}
					}
					try (Scanner classInput = new Scanner(System.in)) {
						if (choice == 1) {
							answer = 0;
							System.out.println("Which Period (class) would you like to sort by? (i.e. English)");
							String input = "";

							while (true) {
								input = classInput.nextLine().trim();
								
								if (input.equalsIgnoreCase("algebra") || input.equalsIgnoreCase("biology") || input.equalsIgnoreCase("english")) {
									break;
								} 
								else {
									System.out.println("Invalid Option");
								}
							}

							String formattedInput = input.substring(0, 1).toUpperCase() + input.substring(1).toLowerCase();
							sortByClassPer(formattedInput);
						}
						else if (choice == 2) {
							System.out.println("Which period number would you like to sort by?");
							int input = 0;
							while (input < 1 || 3 < input) {
								try {
									input = classInput.nextInt();
									if (input < 1 || 3 < input) {
										input = 0;
										System.out.println("Please Reinput");
										classInput.next();
									}
								} catch (Exception e) {
									System.out.println("Please Reinput");
									classInput.next();
								}
							}
							int finalInput = input - 1;
							students = students.stream().sorted(Comparator.comparing((Student s) -> s.getClasses()[finalInput].getName())
							.thenComparing(Comparator.comparing(Student::getLastName)))
							.collect(Collectors.toList());
						}
					}
				}
			}
		}
	}

	public void sortByLastName() {
		students.sort(Comparator.comparing(Student::getLastName));
	}

	public void sortByFirstName() {
		students.sort(Comparator.comparing(Student::getFirstName));
	}

	public void sortByGPA(int gpa) {
		students.sort(Comparator.comparing(Student::getGPA));
		if (gpa == 2) {
			Collections.reverse(students);
		}
	}

	public void sortByClassPer(String period) {
		students = students.stream()
						   .sorted(Comparator.comparingInt((Student s) -> s.getPeriodIndex(period))
						   .thenComparing(Student::getLastName))
    					   .collect(Collectors.toList());
	}

	public void editStudent() {
		try (Scanner input = new Scanner(System.in)) {
			System.out.println("Which student are you looking for?");
			String target = input.nextLine();
			for (Student student : students) {
				if (target.equalsIgnoreCase(student.getFirstName() + " " + student.getLastName())) {
					System.out.println("1 Change Grades");
					System.out.println("2 Change Schedule");
					String option = input.nextLine();
					if (option.equals("1")) {
						changeGrades(student);
						return;
					} 
					else if (option.equals("2")) {
						changeShedule(student);
						return;
					} 
					else {
						System.out.println("Please reinput");
						editStudent();
					}
				}
			}
			List<String> potentinal = search.search(target, students.stream().map(s -> s.getFirstName() + " " + s.getLastName()).collect(Collectors.toList()), 2);
			if (potentinal.size() >= 1) {
				System.out.println("Student not found. Did you mean:");
				for (String s : potentinal) {
					System.out.printf("%-10s %-10s%n", s.split(" ")[0], s.split(" ")[1]);
				}
			}
			else {
				System.out.println("Select a valid student.");
			}
			editStudent();
		}
	}

	public void changeGrades(Student student) {
		try (Scanner input = new Scanner(System.in)) {
			System.out.println("Which class's grade are you changing?");
			System.out.println(" 1) 1st");
			System.out.println(" 2) 2nd");
			System.out.println(" 3) 3rd");
			String period = input.nextLine();
			if (period.equals("1")) {
				System.out.println("Selected: " + student.getClasses()[Integer.parseInt(period) - 1].getName() + "");
				System.out.println("What would you like to change the grade to?");
				String grade = input.nextLine().toUpperCase();
				if (grade.length() > 2) {
					System.out.println("Please assign a valid grade");
				} 
				else {
					student.getClasses()[Integer.parseInt(period) - 1].setGrade(grade);
					System.out.println("New grade set!");
				}
			} 
			else {
				System.out.println("Select an available class.");
				changeGrades(student);
			}
		}
	}

	public void changeShedule(Student student) {
		try (Scanner input = new Scanner(System.in)) {
			System.out.println("Which class's schedule are you changing?");
			System.out.println("1. 1st");
			System.out.println("2. 2nd");
			System.out.println("3. 3rd");
			String period = input.nextLine();

			if (period.equals("1") || period.equals("2") || period.equals("3")) {
				System.out.println("What would you like to change the class to? (Algebra, Biology, English)");
				String schedule = input.nextLine();
				if (schedule.equalsIgnoreCase("English") || schedule.equalsIgnoreCase("Biology") || schedule.equalsIgnoreCase("Algebra")) {
					student.getClasses()[Integer.parseInt(period) - 1].setName(schedule);
				} 
				else {
					System.out.println("choose an available class.");
					changeShedule(student);
				}
			} 
			else {
				System.out.println("Select an available class.");
				changeShedule(student);
			}
		}
	}

}
