package Moveable;

public class Bicycle implements Moveable {
	private String brand;
	public Bicycle(String brand) {
		this.brand = brand;
	}
	@Override
	public String move() {
		return brand + " is moving by pedalinh!";
	}

}
