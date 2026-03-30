package Moveable;

public class Main {

	public static void main(String[] args) {
		Bicycle myBike = new Bicycle("Urana");
		System.out.println(myBike.move());
		
		System.out.println();
		
		Car myCar = new Car("Hyundai");
		System.out.println(myCar.drive());
		System.out.println(myCar.move());
		System.out.println(myCar.refuel());
		 
		System.out.println();
		
		Moveable obj1 = new Bicycle("Giant");
		Moveable obj2 = new Car("BMW");
		System.out.println(obj1.move());
		System.out.println(obj2.move());
		
	}
}
