package lab2.Problem3;

public class CheckingAccount extends Account{
	private int transactions;
	public static final int FREE_TRANSACTIONS = 3;
	private static final double FEE = 0.02;
	public CheckingAccount(int accNumber) {
		super(accNumber);
		this.transactions = 0;
	}
	@Override
	public void deposit(double sum) {
		super.deposit(sum);
		if(sum > 0) transactions++;
	}
	@Override
	public void withdraw(double sum) {
		double before = getBalance();
		super.withdraw(sum);
		if(sum > 0 && getBalance() != before) transactions++; 
	}
	public void deductFee() {
		int paidTransactions = Math.max(0,  transactions - FREE_TRANSACTIONS);
		double totalFee = paidTransactions * FEE;
		if(totalFee > 0 && totalFee <= getBalance()) {
			super.withdraw(totalFee);
		}
		transactions = 0;
	}
	@Override
	public String toString() {
		return "Checking" + "|" + super.toString()+ " | tx = " + transactions;
	}
}
