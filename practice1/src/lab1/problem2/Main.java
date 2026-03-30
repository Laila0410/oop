package lab1.problem2;

import lab1.problem2.Problem2.Years;

public class Main {

    public static void main(String[] args) {

        Problem2 s1 = new Problem2(Years.FRESHMAN, "25B032051");
        Problem2 s2 = new Problem2(Years.SOPHOMORE, "24B032051");

        s1.printInfo();
        s2.printInfo(true);

        System.out.println("University: " + Problem2.UNI);
        System.out.println("Total students: " + Problem2.studentCount);

        Problem2.studentCount++;

        System.out.println("Total students after manual increment: " + Problem2.studentCount);
    }
}
