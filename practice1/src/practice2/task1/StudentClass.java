package practice2.task1;

import practice2.Student;

public class StudentClass {   // <-- обязательно объявляем класс

    public static void main(String[] args) {

        Student sc = new Student("Laila", 1, 2024); // создание объекта
        sc.displayDetails();

        sc.increaseYear();
        sc.displayDetails();
    }
}
