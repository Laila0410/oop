package lab2.Problem4;

public class Series extends Circuit {
	private final Circuit left;
	private final Circuit right;
	
	public Series(Circuit left, Circuit right) {
		this.left = left;
		this.right = right;
	}
	@Override
	public double getResistance() {
		return left.getResistance() + right.getResistance();
	}
	@Override
	public void applyPotentialDiff(double V) {
		this.potentialDiff = V;
		left.applyPotentialDiff(0);
		right.applyPotentialDiff(0);
	}
	
	/*
Circuit left;
Circuit right; 
	 */


}
