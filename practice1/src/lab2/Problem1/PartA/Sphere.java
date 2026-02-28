package lab2.Problem1.PartA;

public class Sphere extends Shape3D{
		private double radius;
		public Sphere(double r){
			this.radius = r;
		}
		@Override
		public double volume() {
			return Math.PI * Math.pow(radius, 3) * (4.0/3.0);
		}
		@Override
		public double surfaceArea() {
			return 4 * Math.PI * Math.pow(radius, 2);
		}
	
}