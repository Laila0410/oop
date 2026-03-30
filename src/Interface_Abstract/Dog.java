package Interface_Abstract;

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    String voice() {
        return "bark, bark!";
    }
}