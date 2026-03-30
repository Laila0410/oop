package Problem6;

import java.util.Objects;

public abstract class Person implements Describable{
    private final String name;
    private final int age;

    private Animal pet;      // мой питомец (владелец) Лейлы 
    private Animal tempPet;  // питомец, за которым я временно смотрю

    protected Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public final String getName() { return name; }
    public final int getAge() { return age; }

    public final Animal getPet() { return pet; }
    public final boolean hasPet() { return pet != null; }

    public final boolean isTakingCareOfPet() { return tempPet != null; }
    public final Animal getTempPet() { return tempPet; }

    // getter&setter Employee/Student/PhDStudent
    public abstract String getOccupation();

    // Назначить питомца (владение)
    public void assignPet(Animal pet) {
        if (pet == null) {
            System.out.println("Pet can't be null");
            return;
        }

        if (this.pet != null) {
            System.out.println(name + " already has a pet");
            return;
        }

        if (!canOwn(pet)) {
            System.out.println(getClass().getSimpleName() + " can't own a " + pet.getClass().getSimpleName());
            return;
        }

        this.pet = pet;
        System.out.println(name + " now owns " + pet.getName());
    }

    public Animal removePet() {
        Animal old = this.pet;
        this.pet = null;
        return old;
    }

    // look after my dog
    public void leavePetWith(Person caretaker) {
        if (caretaker == null) {
            System.out.println("Caretaker can't be null");
            return;
        }

        if (this.pet == null) {
            System.out.println(name + " has no pet to leave");
            return;
        }

        if (caretaker.tempPet != null) {
            System.out.println(caretaker.name + " is already taking care of a pet");
            return;
        }
        if (caretaker instanceof PhDStudent && this.pet instanceof Dog) {
            System.out.println("Cannot leave a Dog with a PhDStudent!");
            return;
        }

        caretaker.tempPet = this.pet;
        this.pet = null;

        System.out.println(name + " left " + caretaker.name + " to take care of the pet.");
    }

    // i took back my pet
    public void retrievePetFrom(Person caretaker) {
        if (caretaker == null) {
            System.out.println("Caretaker can't be null");
            return;
        }

        if (this.pet != null) {
            System.out.println(name + " already has a pet");
            return;
        }

        if (caretaker.tempPet == null) {
            System.out.println(caretaker.name + " is not taking care of any pet");
            return;
        }

        this.pet = caretaker.tempPet;
        caretaker.tempPet = null;

        System.out.println(name + " retrieved the pet back.");
    }
    protected boolean canOwn(Animal pet) {
        return true;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() +
                "{name='" + name + "', age=" + age +
                ", occupation='" + getOccupation() + "'" +
                ", pet=" + (pet == null ? "none" : pet.toString()) +
                ", takingCareOf=" + (tempPet == null ? "none" : tempPet.toString()) +
                "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return age == person.age &&
                Objects.equals(name, person.name) &&
                getClass().equals(person.getClass());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name, age);
    }
    @Override
    public String describe() {
    	return getClass().getSimpleName() + 
    			" " + getName() + ", age " + getAge() + 
    			", " + getOccupation() + 
    			(hasPet() ? ", pet: " + getPet().getName(): ", no pet");
    }
}