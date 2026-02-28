package lab2.Problem1.PartC;
import java.util.Objects;
public abstract class Person{
	private String name;
	private int age;
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
}
	public String getName() { return name;}
	public int getAge() { return age;}
	@Override
	public String toString() {
		return "Person name" + name + ", age" + age + "}";
	}
	@Override
	public boolean equals(Object o) {
		if(this == o) return true;
		if(o == null || getClass() != o.getClass()) return false;
		Person person = (Person) o;
		return age == person.age && Objects.equals(name,  person.name);
	}
	@Override
	public int hushCode() {
		return Objects.hash(name, age);
	}
}
