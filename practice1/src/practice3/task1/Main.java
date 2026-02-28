package practice3.task1;

public class Main {

	public static void main(String[] args) {
		Animal d = new Animal("Animal");
		d.bark();
		d.bark("fast");
		System.out.println(d.getAvgSize());
		Dog c = new Dog("Rex", "Chihuahua");
		c.bark();
		c.bark("energetic");
		c.poop();
		System.out.println(c.getAvgSize());
		System.out.println(c);
		Animal g = new Dog(); // and this is polymorhpism ;
		g.bark();
		g.bark(" suspicious");
		g.poop();
		
		System.out.println(g.getAvgSize());
		// Chihuahua method are override dogs method in the Dog g =new Chihuahua();
	}

}
