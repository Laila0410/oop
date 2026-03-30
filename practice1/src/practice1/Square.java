package practice1;
import java.util.Scanner;
public class Square{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double a = sc.nextDouble();
		
		System.out.println("Area: " + a*a);
		System.out.println("Perimeter: " + a*4);
		System.out.println("The length of diagonal of a square: " + a*Math.sqrt(2));
	}
}