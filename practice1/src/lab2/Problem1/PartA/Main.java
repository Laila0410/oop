package lab2.Problem1.PartA;

public class Main {

	public static void main(String[] args) {
		Shape3D cylinder = new Cylinder(3, 4);
		Shape3D sphere = new Sphere(4);
		Shape3D cube = new Cube(3);
		
		System.out.println("Cylinder: ");
		System.out.println("Volume of cylinder: " + cylinder.volume());
		System.out.println("Surface area of cylinder: " + cylinder.surfaceArea());
		
		System.out.println("Sphere: " );
		System.out.println("Volume of sphere: " +sphere.volume());
		System.out.println("surface area of sphere " + sphere.surfaceArea());
		
		System.out.println("Cube: " );
		System.out.println("Volume of cube: " + cube.volume());
		System.out.println("Surface area of cube " + cube.surfaceArea());
		
	}

}
