package lab2.Problem5;
import java.util.Objects;

public abstract class Animal {
	private final int age;
	private final String name;
	
	public Animal(String name, int age) {
		this.name = name;
		this.age = age;
	}
	public final String getName() {return name;}
	public final int getAge() {return age;}
	public abstract String getSound();
	@Override
	public String toString() {
		return getClass().getSimpleName() + "{name = '" + name + ", sound '" + getSound() + "'}";
 	}
	@Override
	public boolean equals(Object o) {
		if(this == o) return true;
		if(!(o instanceof Animal)) return false;
		Animal animal = (Animal) o;
		return age == animal.age && Objects.equals(name,  animal.name) && getClass().equals(animal.getClass());
	}
	@Override
	public int hashCode() {
		return Objects.hash(getClass(), name, age);
	}
}
