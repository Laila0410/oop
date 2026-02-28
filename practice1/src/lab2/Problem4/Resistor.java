package lab2.Problem4;

public class Resistor extends Circuit {
	private final double resistance;
	public Resistor(double resistance) {
		this.resistance = resistance;
	}
	@Override
	public double getResistance() {
		return resistance;
	}
	@Override
	public void applyPotentialDiff(double V) {
		this.potentialDiff = V;
	}
	/*
	
	 */
	
	
}
