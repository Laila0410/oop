package practice2.task1;
import practice2.Time;

public class Time {   // <-- ВОТ ЧЕГО НЕ ХВАТАЛО

    public static void main(String[] args) {

        Time t = new Time(23, 5, 6);
        System.out.println(t.toUniversal());
        System.out.println(t.toStandard());

        Time t2 = new Time(4, 21, 33); // лучше без 0 впереди

        Time t3 = t.add(t, t2);
        System.out.println(t3.toUniversal());
        System.out.println(t3.toStandard());
    }
}
