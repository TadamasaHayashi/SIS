import java.util.Scanner;

public class SISmain {
	public static void main(String[] args) {
		School school = new School();
		runAdminPanel(school);
		
		// runTesting();
	}

	public static void runTesting() {
		/*
		do not make static references to objects please
		static reference: 
			Object.doThing();
		Non-static reference:
			Object obj = new Object();
			obj.doThing();

		instead of using the class as the object itself it makes an object that can be used removed or more of it made
		its better practice to use it non-staticly
		the only time to use static is when its a ton of variables that are set at runtime and not changed and when used as intended it should be static final
		*/
		TxtFileReader studentInfoReader = new TxtFileReader();
		School school = new School();
		try {
			school.fillStudents(studentInfoReader.readTextFile("//StudentsList.txt"));
		} 
		catch (Exception e) {
			System.out.println("File not found\n Exception: " + e);
		}

		// add testing here
		school.sort();

	}

	public static void runAdminPanel(School school) {
		Scanner userIntInput = new Scanner(System.in);
		TxtFileReader studentInfoReader = new TxtFileReader();
		
		try {
			school.fillStudents(studentInfoReader.readTextFile("StudentsList.txt"));
		} 
		catch (Exception e) {
			System.out.println("File not found\n Exception: " + e);
		}
		
//		for (Student s : school.getStudentList()) System.out.println(s.getFirstName());
//		for (Student s : school.getStudentList()) System.out.println(s.getLastName());
		printStudents(school);
		boolean running = true;
		while (running){
		System.out.println("What would you like to do?\r\n"
				+ "1 )add or delete a student\r\n"
				+ "2 )change student grades/schedule\r\n"
				+ "3 )sort students\r\n");
		int option = userIntInput.nextInt();
		if(option == 1)
			{
			
			}
		else if (option == 2)
			{
			school.editStudent();
			}
		else if (option == 3)
		{
		school.sort();	
		}
		else 
			{
			System.out.println("invalid Option. Try again");
			}
	}
	}
	public static void printStudents(School school) {
		for (Student s : school.getStudentList()) {
			System.out.print(s.getFirstName() + " " + s.getLastName() + " | GPA: " + s.getGPA());
			for(Class c : s.classes) {
				System.out.print(" " + c.getName() + ": " + c.getGrade());
			} 
			System.out.println();
		}
	}
}