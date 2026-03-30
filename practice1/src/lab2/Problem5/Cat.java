package lab2.Problem5;

public class Cat extends Animal{
	public Cat(String name, int age) {
		super(name, age);
	}
	@Override
	public String getSound(){
		return "meow meow";
	}
	public String toString() {
		return "Cat{name" + getName() + "Sound = " +  getSound() + "}";  
	}
}
