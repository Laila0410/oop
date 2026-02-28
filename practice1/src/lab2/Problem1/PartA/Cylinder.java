package lab2.Problem1.PartA;

public class Cylinder extends Shape3D{
	private double radius, height;
	public Cylinder(double r, double h) {
		this.radius = r;
		this.height = h;
	}
	@Override
	public double volume() {
		return Math.PI * Math.pow(radius, 2) * height; 
	}
	@Override
	public double surfaceArea() {
		return Math.PI * 2 * radius * height + 2 * Math.PI * Math.pow(radius, 2); 
	}
}