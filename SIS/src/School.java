import java.util.Scanner;
import java.util.ArrayList;
public class School
	{
		ArrayList<Student> students = new ArrayList<>();
		
		public static void sort()
		{
				int answer = 0;
				Scanner userInput = new Scanner(System.in);
				System.out.println("How would you like to sort?");
				System.out.println("1.) By name");
				System.out.println("2.) By GPA");
				System.out.println("3.) By Period");
				while(answer != 1 && answer != 2 && answer != 3) {
					try {
						answer = userInput.nextInt();
						if(answer > 3 || answer < 1)
						{
							System.out.println("Needs to be 1, 2, or 3");
							
						}
					}
					catch (Exception e) {
						System.out.println("Needs to be 1, 2, or 3");
					}
					userInput.next();
				}
				
				switch(answer)
				{
				case 1:
						{
							answer = 0;
							System.out.println("Would you like it by:");
							System.out.println("1.) Last Name");
							System.out.println("2.) First Name");
							while(answer != 1 && answer != 2 ) {
								try {
									answer = userInput.nextInt();
									if(answer > 2 || answer < 1)
									{
										System.out.println("Needs to be 1 or 2");
										
									}
								}
								catch (Exception e) {
									System.out.println("Needs to be 1 or 2");
								}
								userInput.next();
							}
							
							switch(answer)
							{
							case 1:
									{
										sortByLastName();
									}
							case 2:
									{
										sortByFirstName();									}
							}

						}
				case 2:
						{
							
						}
				case 3:
						{
							
						}
				}
		}
		
		public static void sortByLastName()
		{
			String [] array = new String[students.size()];
			
			for(Student student : students)
			{
				
			}
		}
		public static void sortByFirstName()
			{
				String [] array = new String[students.size()];
				
				for(Student student : students)
				{
					
				}
			}
		public static void sortByGPA(int gpa)
			{
				String [] array = new String[students.size()];
				
				for(Student student : students)
				{
					
				}
			}
		public static void sortByPeriod(int period)
			{
				String [] array = new String[students.size()];
				
				for(Student student : students)
				{
					
				}
			}
		
		public void editStudent() 
		{
			Scanner Input = new Scanner(System.in);
			System.out.println("which student are you looking for?");
			String target = Input.nextLine();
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
