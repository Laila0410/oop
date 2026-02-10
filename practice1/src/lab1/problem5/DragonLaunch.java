package lab1.problem5;

import java.util.Vector;

enum Gender {
    BOY, GIRL
}

class Person {
    private final Gender gender;

    public Person(Gender gender) {
        this.gender = gender;
    }

    public Gender getGender() {
        return gender;
    }
}

public class DragonLaunch {

    private final Vector<Person> kidnapped = new Vector<>();

    public void kidnap(Person p) {
        kidnapped.add(p); // ← ВОТ ЧТО У ТЕБЯ БЫЛО ОБРЕЗАНО
    }

    public boolean willDragonEatOrNot() {

        int top = 0;

        for (int i = 0; i < kidnapped.size(); i++) {

            Person current = kidnapped.get(i);

            if (top > 0 &&
                kidnapped.get(top - 1).getGender() == Gender.BOY &&
                current.getGender() == Gender.GIRL) {

                top--;

            } else {
                kidnapped.set(top, current);
                top++;
            }
        }

        return top > 0;
    }
}
