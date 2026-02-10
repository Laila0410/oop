


package lab1.problem4;

import practice2.Student;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Course course = new Course("CS101", "Object-oriented Programming and Design", 5);

        GradeBook gb = new GradeBook(course);

        Student[] students = {
                new Student("Student A", 1, 1),
                new Student("Student B", 4, 1),
                new Student("Student C", 9, 1),
                new Student("Student D", 10, 1),
                new Student("Student E", 7, 1),
                new Student("Student F", 8, 1),
                new Student("Student G", 11, 1),
                new Student("Student H", 5, 1),
                new Student("Student I", 6, 1),
                new Student("Student J", 87, 1)
        };

        for (Student s : students) gb.addStudent(s);

        Scanner sc = new Scanner(System.in);

        System.out.println("Please, input grades for students:");
        for (Student s : students) {
            while (true) {
                System.out.print(s.getName() + ": ");
                String line = sc.nextLine().trim();
                try {
                    int grade = Integer.parseInt(line);
                    s.setGrade(grade);
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter an integer 0..100.");
                }
            }
        }

        System.out.println();
        gb.displayGradeReport();
    }
}