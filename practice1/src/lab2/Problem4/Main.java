package lab2.Problem4;

public class Main {

	public static void main(String[] args) {
		Circuit a = new Resistor(3.0);
		Circuit b = new Resistor(3.0);
		Circuit c = new Resistor(6.0);
		Circuit d = new Resistor(3.0);
		Circuit e = new Resistor(2.0);
		Circuit f = new Series(a, b);
		Circuit g = new Parallel(c, d);
		Circuit h = new Series(g, e);
		Circuit circuit = new Parallel(h, f);
		double R = circuit.getResistance();
		System.out.println("R = " + R);
		circuit.applyPotentialDiff(10.0);
		System.out.println("I = " + circuit.getCurrent());
		System.out.println("P = " + circuit.getPower());
	}
/*
 *  I = V/R 10/2.4 &&  P = V*I  P = (V^2) / R
R = 
 */
}
