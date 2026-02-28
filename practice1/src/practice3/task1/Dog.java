package practice3.task1;

public class Dog extends Animal{
	protected int avgSize = 10;
	private String breed;

	public Dog() {
		super();
		System.out.println("Dog exist");
	}
	public Dog(String name, String breed) {
		super(name);
		this.breed = breed;
	}
	@Override
	public void bark() {
		System.out.println("yip, yip!");
	}
	@Override
	public void bark(String mood) {
		System.out.println("yip, yip!" + mood);
	}
	@Override
	public void poop() {
		super.poop();
		System.out.println("dog is pooping");
	}
	@Override
	public int getAvgSize() {
		return avgSize;
	}
	@Override
	public String toString() {
		return "Dog[" + super.toString() + ", breed=" + breed + "]";
	}
}
