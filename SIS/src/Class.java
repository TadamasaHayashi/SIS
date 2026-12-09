
public class Class {
	String name;
	String grade;
	String classes;
	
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
	public String getClasses() {
		return classes;
	} 
	public void setClasses(String newClasses) {
		grade = newClasses;
	}
}
