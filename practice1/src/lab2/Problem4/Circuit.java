package lab2.Problem4;

public abstract class Circuit {
	protected double potentialDiff = 0.0;
	
	public abstract double getResistance();
	
	public double getPotentialDiff() {
		return potentialDiff;
	}
	
	public abstract void applyPotentialDiff(double V);
	public double getCurrent() {
		double R = getResistance();
		if(R == 0) return 0;
		return getPotentialDiff()/R;
	}
	
	public double getPower() {
		return getPotentialDiff() * getCurrent();
	}
}
