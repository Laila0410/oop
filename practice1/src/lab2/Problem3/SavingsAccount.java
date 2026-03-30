package lab2.Problem3;

public class SavingsAccount extends Account{
	private double interestRate = 0.02;
	public SavingsAccount(int accNumber, double interestRate) {
		super(accNumber);
		this.interestRate = interestRate;
	}
	
	public void addInterest() {
		double interest = getBalance() * (interestRate / 100.0);
		deposit(interest);
	}
	@Override
	public String toString() {
		return "Savings | " + super.toString() + "| rate = " + interestRate +"%"; 
	}
}
