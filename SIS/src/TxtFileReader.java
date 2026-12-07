import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class TxtFileReader {
	public ArrayList<Student> readTextFile(String filePath) throws IOException {
		Scanner file = new Scanner(new File(filePath));
		ArrayList<Student> students = new ArrayList<>();	
		while (file.hasNext()) {
			String line = file.nextLine();
			String [] studentInfo = line.split(" ");
			String studentFullName = studentInfo[0] + " " +studentInfo[1];

			/*
			// this does the same thing as...
			Class periodOne = new Class(studentInfo[2], studentInfo[3]);
			Class periodTwo = new Class(studentInfo[4], studentInfo[5]);
			Class periodThree = new Class(studentInfo[6], studentInfo[7]);
			Class[] classes = {periodOne, periodTwo, periodThree};
			// ... this but this one below uses less memory
			*/
			Class[] classes = {new Class(studentInfo[2], studentInfo[3]), new Class(studentInfo[4], studentInfo[5]), new Class(studentInfo[6], studentInfo[7])};

			students.add(new Student(studentInfo[0], studentInfo[1], classes));
		}
		
		return students;
	}
}