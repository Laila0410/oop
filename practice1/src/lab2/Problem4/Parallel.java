package lab2.Problem4;

public class Parallel extends Circuit {
	private final Circuit left;
	private final Circuit right;
	public Parallel(Circuit left, Circuit right) {
		this.left = left;
		this.right = right;
	}
	@Override
	public double getResistance() {
		double R1 = left.getResistance();
		double R2 = right.getResistance();
		return (R1 * R2)/(R1 + R2);
	}
	@Override
	public void applyPotentialDiff(double V) {
		this.potentialDiff = V;
		left.applyPotentialDiff(V);
		right.applyPotentialDiff(V);
	}
}
