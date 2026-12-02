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
					System.out.println("selected: " + target + ". what would you like to do?");
					System.out.println("1 Change Grades");
					System.out.println("2 Change Schedule");
					String option = input.nextLine();
					if (option.equals("1")) 
						{
						changeGrades();
						}
					else if (option.equals("2")) 
						{
						changeShedule();
						}
					else 
						{
						System.out.println("choose a valid option");	
						editStudent();
						}
				 }
					 
			}
			 System.out.println("Select a valid student.");
			 }
		public void changeGrades() 
			{
			Scanner input = new Scanner(System.in);
			System.out.println("Which class's grade are you changing?");
			System.out.println("1. 1st");
			System.out.println("2. 2nd");
			System.out.println("3. 3rd");
			String period = input.nextLine();
				if (period.equals("1")) 
					{
					System.out.println("Selected: 1st Period");
					System.out.println("What would you like to change the grade to?");
					}
				else if (period.equals("2")) 
					{
					System.out.println("Selected: 2nd Period");
					System.out.println("What would you like to change the grade to?");
					}
				else if (period.equals("3")) 
					{
					System.out.println("Selected: 3rd Period");
					System.out.println("What would you like to change the grade to?");	
					}
				else 
					{
					System.out.println("Select an available class.");
					changeGrades();
					}
			}
		public void changeShedule() 
			{
			Scanner input = new Scanner(System.in);
			System.out.println("Which class's schedule are you changing?");
			System.out.println("1. 1st");
			System.out.println("2. 2nd");
			System.out.println("3. 3rd");
			String period = input.nextLine();
				if (period.equals("1")) 
					{
					System.out.println("Selected: 1st Period");
					System.out.println("What would you like to change the class to?");
					}
				else if (period.equals("2")) 
					{
					System.out.println("Selected: 2nd Period");
					System.out.println("What would you like to change the class to?");
					}
				else if (period.equals("3")) 
					{
					System.out.println("Selected: 3rd Period");
					System.out.println("What would you like to change the class to?");	
					}
				else 
					{
					System.out.println("Select an available class.");
					changeGrades();
					}
			}
		}
