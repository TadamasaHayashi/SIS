import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class SISmain {
	public static void main(String[] args) {
		School school = new School();
		runAdminPanel(school);
	}

	public static void runAdminPanel(School school) {
		try (Scanner userIntInput = new Scanner(System.in)) {
			TxtFileReader studentInfoReader = new TxtFileReader();
			SearchEngine search = new SearchEngine();

			try {
				String os = System.getProperty("os.name").toLowerCase();
				if (os.contains("win")) {
					school.fillStudents(studentInfoReader.readTextFile("StudentsList.txt"));
				}
				else if (os.contains("mac")) {
					school.fillStudents(studentInfoReader.readTextFile("SIS/StudentsList.txt"));
				}
			} catch (Exception e) {
				System.out.println("File not found\n Exception: " + e);
			}

			while (true) {
				System.out.println("What would you like to do?\r\n"
						+ " 1) Add or delete a student\r\n"
						+ " 2) Change student grades/schedule\r\n"
						+ " 3) Sort students\r\n"
						+ " 4) List Students\r\n"
						+ " 5) End Program\r");
				int option = 0;
				try {
					option = userIntInput.nextInt();
				} 
				catch (Exception e) {
					System.out.println("Invalid Option. Try again");
					option = 0;
					userIntInput.next();
					continue;
				}
				
				if (option == 1) {
					System.out.println("Would you like to add or remove a student?\n 1) Add\n 2) Remove");
					option = 0;
					while (option == 0) {
						try {
							option = userIntInput.nextInt();
							if (option < 1  || option > 5) {
								System.out.println("Please Reinput");
								option = 0;
							}
						}
						catch (Exception e) {
							System.out.println("Please Reinput");
						}
					}
					if (option == 1) {
						try (Scanner input = new Scanner(System.in)) {
							System.out.println("Please input first name");
							String fn = validInputTest(input);
							System.out.println("Please input last name");
							String ln = validInputTest(input);
							System.out.println("Please input the name of their first class");
							String fcn = validInputTest(input);
							System.out.println("Please input the grade they have in their first class");
							String fcg = validInputTest(input);
							System.out.println("Please input the name of their second class");
							String scn = validInputTest(input);
							System.out.println("Please input the grade they have in their second class");
							String scg = validInputTest(input);
							System.out.println("Please input the name of their third class");
							String tcn = validInputTest(input);
							System.out.println("Please input the grade they have in their third class");
							String tcg = validInputTest(input);
							Class[] classes = {new Class(fcn, fcg), new Class(scn, scg), new Class(tcn, tcg)};
							school.addStudent(new Student(fn, ln, classes));
							System.out.println("Added Student\n");
						}
					}
					else if (option == 2) {
						System.out.println("Who would you like to remove?");
						try (Scanner input = new Scanner(System.in)) {
							String name = "";
							while (name.equals("")) {							
								String enteredName = input.nextLine();
								name = enteredName;
								if (school.getStudentList().stream().anyMatch(s -> (s.getFirstName() + " " + s.getLastName()).equalsIgnoreCase(enteredName))) {
									school.removeStudent(name);
									System.out.println("Removed " + name + "\n");
								}
								else {
									List<String> potentinal = search.search(name, school.getStudentList().stream().map(s -> s.getFirstName() + " " + s.getLastName()).collect(Collectors.toList()), 2);
									if (potentinal.size() >= 1) {
										System.out.println("Student not found. Did you mean:");
										for (String s : potentinal) {
											System.out.printf("%-10s %-10s%n", s.split(" ")[0], s.split(" ")[1]);
										}
									}
									else {
										System.out.println("Select a valid student.");
									}
									name = "";
								}
							}
						}
					}
				}
				else if (option == 2) {
					school.editStudent();
				} 
				else if (option == 3) {
					school.sort();
					printStudents(school);
				} 
				else if (option == 4) {
					printStudents(school);
				}
				else if (option == 5) {
					System.exit(0);
				}
				else {
					System.out.println("Invalid Option. Try again");
				}
			}
		}
	}

	public static void printStudents(School school) {
		for (Student student : school.getStudentList()) {
			System.out.printf("%-10s %-10s | GPA: %-10.2f", student.getFirstName(), student.getLastName(), student.getGPA());
			for (Class classroom : student.classes) {
				System.out.printf(" %-2s: %-10s", classroom.getGrade(), classroom.getName());
			}
			System.out.println();
		}
	}

	public static String validInputTest(Scanner input) {
		boolean fakeFlag = true;
		while (fakeFlag) {
			try {
				String ans = input.nextLine();
				return ans;
			}
			catch (Exception e) {
				System.out.println("Please Reinput");
				input.next();
			}
		}
		return "";
	}
}