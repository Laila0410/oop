package Interface_Abstract;

public abstract class Animal {  
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    abstract String voice();

    public String getName() {
        return name;
    }
}