
public class Class {
	String name;
	String grade;
	
	public Class (String name, String grade) {
		this.name = name;
		this.grade = grade;
	}

	public String getName() {
		return name;
	}

	public String getGrade() {
		return grade;
	} 
	public void setGrade(String newGrade) {
		grade = newGrade;
	}
}
