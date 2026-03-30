package lab2.Problem5;

public class Fish extends Animal{
	public Fish(String name, int age) {
		super(name, age);
	}
	@Override
	public String getSound() {
		return "(silent)";
	}
	public String toString() {
		return "name '{" + getName() + "sound = " + getSound() + ".}'";
	}
}
