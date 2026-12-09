public class Student {
    String firstName;
    String lastName;
    Class[] classes;

    @Deprecated 
    public Student(String firstName, String lastName, String per1, String per1Grade, String per2, String per2Grade, String per3, String per3Grade) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.classes = new Class[] {new Class(per1, per1Grade), new Class(per2, per2Grade), new Class(per3, per3Grade)};
    }

    public Student(String firstName, String lastName, Class[] classes) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.classes = classes;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public void editFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public void editLastName(String lastName) {
        this.lastName = lastName;
    }

    public double getGPA() {
        return calcGPA(this.classes);
    }

    private double calcGPA(Class[] classes) {
        return calcGPA(classes[0].getGrade(), classes[1].getGrade(), classes[2].getGrade());
    }

    private double calcGPA(String per1, String per2, String per3) {
        String val = per1;
        double total = 0.0;
        for (int i = 0; i < 3; i++) {
            switch (val.substring(0,1).toLowerCase()) {
                case "a":
                    total += 4.0;
                    break;
                case "b":
                    total += 3.0;
                    break;
                case "c":
                    total += 2.0;
                    break;
                case "d":
                    total += 1.0;
                    break;
                case "f":
                    total += 0.0;
                    break;
            }
            if (val.length() > 1) {
                switch (val.substring(1)) {
                    case "+":
                        if (!val.substring(0,1).equals("a")) total += 0.3;
                        break;
                    case "-":
                        if (!val.substring(0,1).equals("d")) total -= 0.3;
                        break;
                }
            }
            if (i == 0) val = per2;
            if (i == 1) val = per3;
        }
        return (long) ((total / 3 > 4.0 ? 4.0 : total / 3) * 10) / 10.0;
    }
}
