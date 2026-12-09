
import java.util.Scanner;
import java.util.ArrayList;


public class School {

	ArrayList<Student> students = new ArrayList<>();
	
	public School () {}

	public void fillStudents(ArrayList<Student> s) {
		this.students = s;
	}
	
	public School(ArrayList<Student> s) {
		this.students = s;
	}

	public ArrayList<Student> getStudentList() {
		return students;
	}

	public void sort() {
		int answer = 0;
		Scanner userInput = new Scanner(System.in);
		System.out.println("How would you like to sort?");
		System.out.println("1.) By name");
		System.out.println("2.) By GPA");
		System.out.println("3.) By Period");
		while (answer != 1 && answer != 2 && answer != 3) {
			try {
				answer = userInput.nextInt();
				if (answer > 3 || answer < 1) {
					System.out.println("Needs to be 1, 2, or 3");

				}
			} 
			catch (Exception e) {
				System.out.println("Needs to be 1, 2, or 3");
			}
			userInput.next();
		}

		switch (answer) {
			case 1: {
				answer = 0;
				System.out.println("Would you like it by:");
				System.out.println("1.) Last Name");
				System.out.println("2.) First Name");
				while (answer != 1 && answer != 2) {
					try {
						answer = userInput.nextInt();
						if (answer > 2 || answer < 1) {
							System.out.println("Needs to be 1 or 2");

						}
					} 
					catch (Exception e) {
						System.out.println("Needs to be 1 or 2");
					}
					userInput.next();
				}
				switch (answer) {
					case 1: {
						sortByLastName();
					}
					case 2: {
						sortByFirstName();
					}
				}
			}
				case 2:
						{
							answer = 0;
							System.out.println("How would you like to sort the GPA");
							System.out.println("1.) Lowest to Highest");
							System.out.println("2.) Highest to Lowest");
							while(answer > 2 || answer < 1) {
								try {
									answer = userInput.nextInt();
									if(answer > 2 || answer < 1)
									{
										System.out.println("Needs to be either 1 or 2");
									}
								}
								catch (Exception e) {
									System.out.println("Needs to be either 1 or 2");
								}
								userInput.next();
							}
							
							sortByGPA(answer);
							
						}
				case 3:
						{
							answer = 0;
							System.out.println("which Period would you like to sort by?");
							System.out.println("1.) First to Last");
							System.out.println("2.) Last to First");
							while(answer > 2 || answer < 1) {
								try {
									answer = userInput.nextInt();
									if(answer > 2 || answer < 1)
									{
										System.out.println("Needs to be between 1 and 3");
									}
								}
								catch (Exception e) {
									System.out.println("Needs to be between 1 and 3");
								}
								userInput.next();
							}
							
							sortByPeriod(answer);
						}
				

				}
	}
		


	public void sortByLastName() {
		for (int i = 0; i < students.size(); i ++) {
			int minIndex = i;
			for(int j = i + 1; j < students.size(); j++) {
				if(students.get(i).getLastName().compareTo(students.get(j).getLastName()) >= 0)
				{
					minIndex = j;
				}
			}
		Student temp = students.get(i);
		students.set(i, students.get(minIndex));
		students.set(minIndex, temp);
		}
	}

	public void sortByFirstName() {

		for (int i = 0; i < students.size(); i ++) {
			int minIndex = 1;
			for(int j = i + 1; j < students.size(); j ++)
			{
				if(students.get(i).getFirstName().compareTo(students.get(j).getFirstName()) >= 0)
				{
					minIndex = j;
				}
			}
			Student temp = students.get(i);
			students.set(i, students.get(minIndex));
			students.set(minIndex, temp);
		}
	}

	public void sortByGPA(int gpa) {
			if(gpa == 1)
			{
				for (int i = 0; i < students.size(); i ++) {
					int minIndex = 1;
					for(int j = i + 1; j < students.size(); j ++)
					{
						if(students.get(i).getGPA() >= students.get(j).getGPA)
						{
							minIndex = j;
						}
					}
					Student temp = students.get(i);
					students.set(i, students.get(minIndex));
					students.set(minIndex, temp);
				}
			}
			else if(gpa == 2)
			{
				for (int i = 0; i < students.size(); i ++) {
					int minIndex = 1;
					for(int j = i + 1; j < students.size(); j ++)
					{
						if(students.get(i).getGPA() <= students.get(j).getGPA)
						{
							minIndex = j;
						}
					}
					Student temp = students.get(i);
					students.set(i, students.get(minIndex));
					students.set(minIndex, temp);
				}
			}
			else
			{
				System.out.println("GPA error");
			}
	}

	public void sortByPeriod(int period) {
			if(period == 1)
			{
				for (int i = 0; i < students.size(); i ++) {
					int minIndex = 1;
					for(int j = i + 1; j < students.size(); j ++)
					{
						if(students.get(i).getPeriod() >= students.get(j).getPeriod)
						{
							minIndex = j;
						}
					}
					Student temp = students.get(i);
					students.set(i, students.get(minIndex));
					students.set(minIndex, temp);
				}
			}
			else if(period == 2)
			{
				for (int i = 0; i < students.size(); i ++) {
					int minIndex = 1;
					for(int j = i + 1; j < students.size(); j ++)
					{
						if(students.get(i).getPeriod() <= students.get(j).getPeriod)
						{
							minIndex = j;
						}
					}
					Student temp = students.get(i);
					students.set(i, students.get(minIndex));
					students.set(minIndex, temp);
				}
			}
			else
			{
				System.out.println("Period placement error");
			}
	}

	public void editStudent() {
		Scanner input = new Scanner(System.in);
		System.out.println("which student are you looking for?");
		String target = input.nextLine();
		for (Student student : students) {
			if (target.equals(student.getFirstName() + " " + student.getLastName())) {
				System.out.println("selected: " + target + ". what would you like to do?");
				System.out.println("1 Change Grades");
				System.out.println("2 Change Schedule");
				String option = input.nextLine();
				if (option.equals("1")) {
					changeGrades(student);
				} 
				else if (option.equals("2")) {
					changeShedule(student);
				} 
				else {
					System.out.println("choose a valid option");
					editStudent();
				}
			}
		}
		System.out.println("Select a valid student.");
	}

	public void changeGrades(Student student) {
		Scanner input = new Scanner(System.in);
		System.out.println("Which class's grade are you changing?");
		System.out.println("1. 1st");
		System.out.println("2. 2nd");
		System.out.println("3. 3rd");
		String period = input.nextLine();
		if (period.equals("1")) {
			System.out.println("Selected: 1st Period");
			System.out.println("What would you like to change the grade to?");
			String grade = input.nextLine().toUpperCase();
				if (grade.length()>1) 
				{
				System.out.println("assign a real grade please");
				}
				else 
					{
					student.classes[0].setGrade(grade);
					System.out.println("New grade set!");
					}
			
		} 
		else if (period.equals("2")) {
			System.out.println("Selected: 2nd Period");
			System.out.println("What would you like to change the grade to?");
			String grade = input.nextLine().toUpperCase();
				if (grade.length()>1) 
				{
					System.out.println("assign a real grade please");
				}
				else 
					{
					student.classes[1].setGrade(grade);
					System.out.println("New grade set!");
					}
		} 
		else if (period.equals("3")) {
			System.out.println("Selected: 3rd Period");
			System.out.println("What would you like to change the grade to?");
			String grade = input.nextLine().toUpperCase();
				if (grade.length()>1) 
				{
					System.out.println("assign a real grade please");
				}
				else 
					{
					student.classes[2].setGrade(grade);
					System.out.println("New grade set!");
					}
		} 
		else {
			System.out.println("Select an available class.");
			changeGrades(student);
		}
	}

	public void changeShedule(Student student) {
		Scanner input = new Scanner(System.in);
		System.out.println("Which class's schedule are you changing?");
		System.out.println("1. 1st");
		System.out.println("2. 2nd");
		System.out.println("3. 3rd");
		String period = input.nextLine();
		
		if (period.equals("1")) {
			System.out.println("Selected: 1st Period");
			System.out.println("What would you like to change the class to? (Algebra, Biology, English)");
			String schedule = input.nextLine();
			if (schedule.equals("English") || schedule.equals("Biology") || schedule.equals("Algebra")) 
				{
					student.classes[0].setClasses(schedule);
				}
			else 
				{
					System.out.println("choose an available class.");
					changeShedule(student);
				}
		} 
		else if (period.equals("2")) {
			System.out.println("Selected: 2nd Period");
			System.out.println("What would you like to change the class to?(Algebra, Biology, English)");
			String schedule = input.nextLine();
			if (schedule.equals("English") || schedule.equals("Biology") || schedule.equals("Algebra")) 
				{
					student.classes[1].setClasses(schedule);
				}
			else 
				{
					System.out.println("choose an available class.");
					changeShedule(student);
				}
		
		} 
		else if (period.equals("3")) {
			System.out.println("Selected: 3rd Period");
			System.out.println("What would you like to change the class to?(Algebra, Biology, English)");
			String schedule = input.nextLine();
			if (schedule.equals("English") || schedule.equals("Biology") || schedule.equals("Algebra")) 
				{
					student.classes[2].setClasses(schedule);
				}
			else 
				{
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
