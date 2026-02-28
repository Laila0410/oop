package lab2.Problem1.PartC;

import java.util.Objects;

public class Employee extends Person {
	private String employeeId;
	public Employee(String name, int age, String employeeId) {
		super(name, age);
		this.employeeId = employeeId;
	}
	public String getEmployeeId() {return employeeId;}
	@Override
	public String toString() {
		return "Employee {name'" + getName() + "', age = " + getAge() 
		+ ", employeeId " + "'}";
	}
	@Override
	public boolean equals(Object o) {
		if(this == o) return true;
		if(o == null || getClass() != o.getClass()) return false;
		Employee employee = (Employee) o;
		return getAge() == employee.getAge()
				&& Objects.equals(getName(), employee.getName())
				&& Objects.equals(employeeId, employee.employeeId);
	}
	@Override
	public int hashCode() {
		return Objects.hash(getName(), getAge(), employeeId);
	}
}
