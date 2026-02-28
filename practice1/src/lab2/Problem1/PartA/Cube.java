package lab2.Problem1.PartA;

public class Cube extends Shape3D{
	private double sideLength;
	public Cube(double a) {
		this.sideLength = a;
	}
	@Override
	public double volume() {
		return Math.pow(sideLength, 3);
	}
	@Override
	public double surfaceArea() {
		return Math.pow(sideLength, 2) * 6;
	}
	
}