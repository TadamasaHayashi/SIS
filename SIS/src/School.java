import java.util.Scanner;
import java.util.ArrayList;
public class School
	{
		ArrayList<Student> students = new ArrayList<>();
		
		
		public void sortByLastName()
		{
			String [] array = new String[students.size()];
			
			for(Student student : students)
			{
				
			}
		}
		public void editStudent() 
		{
			Scanner input = new Scanner(System.in);
			System.out.println("which student are you looking for?");
			String target = input.nextLine();
			 for (Student student : students)
			 {
				 if (target.equals(student.getFirstName() + " " + student.getLastName()));
				 {
					
				 }
			 }
		}
	}
