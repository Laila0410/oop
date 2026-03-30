package Moveable;

public class Car implements Driveable{
	private String brand;
	public Car(String brand) {
		this.brand = brand;
	}
	@Override
	public String move() {
		return brand + " is moving";
	}
	@Override
	public String drive() {
		return brand + " is driving on the road";
	}
	@Override
	public String refuel() {
		return brand + " is refueling at the station!";
	}
}
