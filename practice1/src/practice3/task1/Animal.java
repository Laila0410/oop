package practice3.task1;

public class Animal {
int avgSize = 20;
protected String name;
public  Animal() {
	System.out.println("Animal created");
}
public Animal(String name) {
	this.name = name;
	System.out.println("Animal with name created");
}
public void bark() {
	//bark(String mood);
	System.out.println("bark, bark!");
}
public void bark(String mood) {
	System.out.println("bark, bark! mood : " + mood);
}

	public void poop() {
		//super.poop();
		System.out.println("Animal is pooping");
	}
	public int getAvgSize() {
		return avgSize;
	}
	public String toString() {
		return "Animal[name=" + name + "]";
	}

}
