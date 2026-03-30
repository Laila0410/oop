package practice2;

public class Student {

    private String studName;
    private int studId;
    private int studYear;
    private int grade; // ← ВАЖНО

    public Student(String name, int id, int year) {
        this.studName = name;
        this.studId = id;
        this.studYear = year;
        this.grade = 0;
    }

    // ===== required for GradeBook =====
    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        if (grade < 0) grade = 0;
        if (grade > 100) grade = 100;
        this.grade = grade;
    }

    public String getName() {
        return studName;
    }

    // ===== your old methods (OK) =====
    public void displayDetails() {
        System.out.println("Name - " + studName);
        System.out.println("Id - " + studId);
        System.out.println("Year - " + studYear);
    }

    public void increaseYear() {
        studYear += 1;
    }
}
	