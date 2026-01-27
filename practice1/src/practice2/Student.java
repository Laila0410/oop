package practice2;

public class Student {

    private String studName;
    private int studId;
    private int studYear;

    public Student(String name, int id, int year) {
        this.studName = name;
        this.studId = id;
        this.studYear = year;
    }

    public void displayDetails() {
        System.out.println("Name - " + studName);
        System.out.println("Id - " + studId);
        System.out.println("Year - " + studYear);
    }

    public void increaseYear() {
        studYear+=1;
    }

    public static void main(String[] args) {
        Student sc = new Student("Laila", 1, 2024);
        sc.displayDetails();
        sc.increaseYear();
        sc.displayDetails();
    }
}
