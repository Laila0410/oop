package Interface_Abstract;

public class Cat extends Animal implements IAnimal{
	public Cat(String name) {
		super(name);
	}
	@Override
	public String voice() {
		return "meow, meow!";
		
	}
	@Override
	public String getName() {
	    return "Cat's name: " + super.getName(); 
	}
	
}
