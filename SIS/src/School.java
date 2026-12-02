import java.util.Scanner;
import java.util.ArrayList;
public class School
	{
		ArrayList<Student> students = new ArrayList<>();
		
		public void sort(int info)
		{
				
		}
		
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
			System.out.println("selected:" + target);
			System.out.print(". what would you like to do?");
			System.out.println("1. Change Grades");
			System.out.println("2. Change Schedule");
			String option = input.nextLine();
				 }
					 
				 }
			 System.out.println("Select a valid student.");
			 }
		}
