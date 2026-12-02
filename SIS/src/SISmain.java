public class SISmain {
	public static void main(String[] args) {
		runAdminPanel();
		School.sort();
	}

	public static void runAdminPanel() {
		TxtFileReader studentInfoReader = new TxtFileReader();
		School school;
		try {
			for (Student student : studentInfoReader.readTextFile("SIS/StudentsList.txt")) System.out.println(student.getFirstName());
			// school = new School(studentInfoReader.readTextFile("StudentsList.txt"));
		} catch (Exception e) {
			System.out.println("File not found\n Exception: " + e);
		}
	}
}