package lab2.Problem5;

public class Dog extends Animal {

    public Dog(String name, int age) {
        super(name, age);
    }
    @Override
    public String getSound() {
        return "bark bark";
    }
    @Override
    public String toString() {
        return "Dog{name='" + getName() + "', sound='" + getSound() + "'}";
    }
}