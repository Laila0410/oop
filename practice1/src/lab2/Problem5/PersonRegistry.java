package lab2.Problem5;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PersonRegistry {
    private final List<Person> people = new ArrayList<>();

    public void addPerson(Person p) {
        if (p == null) throw new IllegalArgumentException("person cannot be null");
        people.add(p);
    }

    public boolean removePerson(Person p) {
        return people.remove(p);
    }

    public List<Person> findPeopleWithoutPets() {
        return people.stream().filter(p -> !p.hasPet()).collect(Collectors.toList());
    }

    public List<Person> getAll() {
        return List.copyOf(people);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Registry:\n");
        for (Person p : people) sb.append("  ").append(p).append("\n");
        return sb.toString();
    }
}