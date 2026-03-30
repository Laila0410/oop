package Problem6;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Animal bird = new Bird("Stella", 5);
        Animal cat  = new Cat("Luna", 3);
        Animal dog  = new Dog("Rex", 4);

        Person laila = new Employee("Laila", 19, "IS");
        Person alice = new PhDStudent("Alice", 26, "Comp. Science");

        System.out.println("Sound's of animal");
        bird.makeSound();
        cat.makeSound();
        dog.makeSound();

        System.out.println(" Assign Pet === ");
        laila.assignPet(bird);

        PersonRegistry registry = new PersonRegistry();
        registry.addPerson(laila);
        registry.addPerson(alice);

        laila.leavePetWith(alice);
        System.out.println(registry);

        laila.retrievePetFrom(alice);
        System.out.println(registry);

        System.out.println("Describe's===");
        System.out.println(laila.describe());
        System.out.println(alice.describe());

        System.out.println("Comparense=== ");
        Animal[] animals = {cat, dog, bird};
        Arrays.sort(animals);
        for (Animal a : animals) {
            System.out.println(a.getName() + " - age: " + a.getAge());
        }

        System.out.println("Cloneable=== ");
        Animal cloned = dog.clone();
        System.out.println("Original: " + dog);
        System.out.println("Clone:    " + cloned);
        System.out.println("Equal:    " + dog.equals(cloned));
        System.out.println("Same obj: " + (dog == cloned));
    }
}
















/*
package Problem6;
public class Main {

	public static void main(String[] args) {
		Person laila = new Employee("laila", 19, "IS");
        Person alice = new PhDStudent("Alice", 26, "Comp. Science");

        Animal stella = new Bird("Stella", 5);
        laila.assignPet(stella);

        PersonRegistry registry = new PersonRegistry();
        registry.addPerson(laila);
        registry.addPerson(alice);

        // Laila уезжает и оставляет Rex у Alice
        laila.leavePetWith(alice);
        System.out.println(registry);

        // Laila возвращается и забирает Rex
        laila.retrievePetFrom(alice);
        System.out.println(registry);
        
		
	}

}
*/
