package lab2.Problem3;
import java.util.Vector;
public class Bank {
	private Vector<Account> accounts = new Vector<>();
	public void openAccount(Account a) {
		if(a == null) return;
		accounts.add(a);
	}
	public boolean closeAccount(int accNumber) {
		for(int i = 0; i < accounts.size(); i++) {
			if(accounts.get(i).getAccountNumber() == accNumber) {
				accounts.remove(i);
				return true;
			}
		}
		return false;
	}
	public Account findAccount(int accNumber) {
		for(Account a : accounts) {
			if(a.getAccountNumber() == accNumber) return a;
		}
		return null;
	}
	public void update() {
		for(Account a : accounts) {
			if (a instanceof SavingsAccount) {
			    ((SavingsAccount) a).addInterest();
			}else if (a instanceof CheckingAccount) {
				((CheckingAccount) a).deductFee();
			}
		}
	}
	public void printAll() {
		for (Account a : accounts) {
			a.print();
		}
	}
}
