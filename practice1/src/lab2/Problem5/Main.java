package lab2.Problem5;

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
