package Interface_Abstract;

public class Main_Abs {

    public static void main(String[] args) {
        Dog myDog = new Dog("Arbuzik");
        System.out.println("Dog's name: " + myDog.getName());
        System.out.println("Dog's voice: " + myDog.voice());
        //myDog.voice();
    }
}