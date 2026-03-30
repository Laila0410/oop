package lab2.Problem3;

public class Main {

	public static void main(String[] args) {
		Bank bank = new Bank();
		SavingsAccount sav = new SavingsAccount(101, 5.0);
		CheckingAccount chk = new CheckingAccount(202);
		Account simple = new Account(303);
		
		bank.openAccount(sav);
		bank.openAccount(chk);
		bank.openAccount(simple);
		
		sav.deposit(100);
		chk.deposit(10);
		chk.deposit(10);
		chk.deposit(10);
		chk.deposit(10);
		simple.deposit(50);
		
		simple.transfer(20, sav);
		
		System.out.println("Before transactions: ");
		bank.printAll();
		
		bank.update();
		
		System.out.println("After update transactions: ");
		bank.printAll();
		
		System.out.println(bank.closeAccount(303));
		System.out.println("After closing the transactions: ");
		bank.printAll();
		
		
	}

}
