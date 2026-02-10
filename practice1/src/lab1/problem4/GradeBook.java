package lab1.problem4;

import practice2.Student;
import java.util.ArrayList;

public class GradeBook {

    private final Course course;
    private final ArrayList<Student> students;

    public GradeBook(Course course) {
        this.course = course;
        this.students = new ArrayList<>();
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public void displayMessage() {
        System.out.println("Welcome to the grade book for " + course.getName() + " " + course.getDescription());
    }

    public double determineClassAverage() {
        if (students.isEmpty()) return 0.0;

        int sum = 0;
        for (Student s : students) sum += s.getGrade();
        return (double) sum / students.size();
    }

    public Student getBestStudent() {
        if (students.isEmpty()) return null;
        Student best = students.get(0);
        for (Student s : students) {
            if (s.getGrade() > best.getGrade()) best = s;
        }
        return best;
    }

    public Student getWorstStudent() {
        if (students.isEmpty()) return null;
        Student worst = students.get(0);
        for (Student s : students) {
            if (s.getGrade() < worst.getGrade()) worst = s;
        }
        return worst;
    }

    // Letter grade counts (A/B/C/D/F)
    private int[] getLetterCounts() {
        int a = 0, b = 0, c = 0, d = 0, f = 0;
        for (Student s : students) {
            int g = s.getGrade();
            if (g >= 90) a++;
            else if (g >= 80) b++;
            else if (g >= 70) c++;
            else if (g >= 60) d++;
            else f++;
        }
        return new int[]{a, b, c, d, f};
    }

    // Bar chart 00-09 ... 90-99, 100
    public void outputBarChart() {
        int[] freq = new int[11]; // 0..10
        for (Student s : students) {
            int g = s.getGrade();
            int index = (g == 100) ? 10 : (g / 10);
            freq[index]++;
        }

        System.out.println();
        System.out.println("Grades distribution:");
        for (int i = 0; i < 10; i++) {
            int low = i * 10;
            int high = i * 10 + 9;
            System.out.printf("%02d-%02d: ", low, high);
            for (int k = 0; k < freq[i]; k++) System.out.print("*");
            System.out.println();
        }
        System.out.print("100:   ");
        for (int k = 0; k < freq[10]; k++) System.out.print("*");
        System.out.println();
    }

    public void displayGradeReport() {
        displayMessage();
        System.out.println();

        double avg = determineClassAverage();
        Student worst = getWorstStudent();
        Student best = getBestStudent();

        System.out.printf("Class average is %.2f. ", avg);
        if (worst != null) System.out.print("Lowest grade is " + worst.getGrade() + " (" + worst + "). ");
        if (best != null) System.out.print("Highest grade is " + best.getGrade() + " (" + best + ").");
        System.out.println();

        int[] letters = getLetterCounts();
        System.out.println();
        System.out.println("Letter grade frequency:");
        System.out.println("A: " + letters[0]);
        System.out.println("B: " + letters[1]);
        System.out.println("C: " + letters[2]);
        System.out.println("D: " + letters[3]);
        System.out.println("F: " + letters[4]);

        outputBarChart();
    }

    @Override
    public String toString() {
        return "GradeBook{course=" + course + ", students=" + students.size() + "}";
    }
}
