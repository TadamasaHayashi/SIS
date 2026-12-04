public class SISmain {
	public static void main(String[] args) {
		runAdminPanel();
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
			school.fillStudents(studentInfoReader.readTextFile("SIS/res/StudentsList.txt"));
		} 
		catch (Exception e) {
			System.out.println("File not found\n Exception: " + e);
		}

		// add testing here
		school.sort();

	}

	public static void runAdminPanel() {
		TxtFileReader studentInfoReader = new TxtFileReader();
		School school = new School();
		try {
			school.fillStudents(studentInfoReader.readTextFile("SIS/res/StudentsList.txt"));
		} 
		catch (Exception e) {
			System.out.println("File not found\n Exception: " + e);
		}
		
		for (Student s : school.getStudentList()) System.out.println(s.getFirstName());
	}
}