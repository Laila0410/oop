package lab2.Problem1.PartC;

import java.util.HashSet;

public class Main {

	public static void main(String[] args) {
		HashSet<Employee> set = new HashSet<>();
		set.add(new Employee ("Laila", 20, "24B02051"));
		set.add(new Employee ("Kazyna" , 19, "25B49052"));
		
		System.out.println("Set size: " + set.size());
		for(Employee e : set) {
			System.out.println(e);
		}
	}

}
