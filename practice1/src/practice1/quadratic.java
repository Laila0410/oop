package practice1;
import java.util.Scanner;
public class quadratic{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double a = sc.nextDouble();
		double b = sc.nextDouble();
		double c = sc.nextDouble();
		// the formula for quadratic equation is D = Math.sqrt(b^2 - 4*a*c);
		double D = b*b - 4*a*c;
		double sqrtD = Math.sqrt(D);
		double x1 = (-b+sqrtD)/(2*a);
		double x2 = (-b-sqrtD)/(2*a);
		//Scanner.closed();
		if(D < 0) {
			System.out.println("error, the quadratic equation is negative");
		}else if(D > 0) {
			
			System.out.println("x1 = " + x1);
			System.out.println("x2 = " + x2);
		}
		else {
			System.out.println("x1, x2 = " + x1);
		}
	}
}