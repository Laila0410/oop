package lab2.Problem1.PartA;

public abstract class Shape3D {
	public abstract double volume();
	public abstract double surfaceArea();
}



















/*
 *public class Cylinder extends Shape3D{
	private double radius, height;
	public Cylinder(double r, double h) {
		this.radius = r;
		this.height = h;
	}
	@Override
	public double volume() {
		return Math.PI * Math.pow(radius, 2) * height; 
	}
	public double surfaceArea() {
		return Math.PI * 2 * radius * height + 2 * Math.PI * Math.pow(radius, 2); 
	}
}
public class Sphere extends Shape3D{
		private double radius, height;
		public Sphere(double r, double h){
			this.radius = r;
			this.height = h;
		}
		@Override
		public double volume() {
			return Math.PI * Math.pow(radius, 3) * (4/3);
		}
		public double surfaceArea() {
			return 4 * math.PI * Math.pow(radius, 2);
		}
	
}
public class Cube extends Shpere3D{
	private double sideLength;
	public Cube(double a) {
		this.sideLength = a;
	}
	@Override
	public double volume() {
		return Math.pow(sideLength, 3);
	}
	public double surfaceArea() {
		return Math.pow(sideLength, 2) * 6;
	}
	
} 
 */
