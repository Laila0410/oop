package lab1.problem5;

public class Main {

    public static void main(String[] args) {

        DragonLaunch dragon = new DragonLaunch();

        dragon.kidnap(new Person(Gender.GIRL));
        dragon.kidnap(new Person(Gender.BOY));
        dragon.kidnap(new Person(Gender.BOY));
        dragon.kidnap(new Person(Gender.GIRL));


        if (dragon.willDragonEatOrNot()) {
            System.out.println("Dragon will eat!");
        } else {
            System.out.println("No lunch for the dragon!");
        }
    }
}
