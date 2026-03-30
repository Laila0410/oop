package Interface_Abstract;
public class Main_Int{

    public static void main(String[] args) {
        Cat myCat = new Cat("Luna");
        System.out.println(myCat.getName());  
        System.out.println("Cat makes sounds: " + myCat.voice());
        //myCat.voice();
    }

}