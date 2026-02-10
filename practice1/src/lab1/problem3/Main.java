package lab1.problem3;

public class Main {

    public static void main(String[] args) {

        Temperature t1 = new Temperature(25, 'C');
        System.out.println("25C in Fahrenheit = " + t1.getFahrenheit());

        Temperature t2 = new Temperature(77, 'F');
        System.out.println("77F in Celsius = " + t2.getCelsius());

        Temperature t3 = new Temperature();
        System.out.println("Default temperature = " + t3.getCelsius() + "C");
    }
}
