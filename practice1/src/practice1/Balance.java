package practice1;
import java.util.Scanner;
public class Balance{
	public static void main(String[] arg) {
		
		int balance = 0;
		System.out.println("Your current balance is: " + balance);
		System.out.println("Please enter your money: ");
		Scanner sc = new Scanner(System.in);
		int MyMoney = sc.nextInt();
		balance+=MyMoney;
		System.out.println("Your inserted " + MyMoney + " after insertion your balance is " + balance);
		
	}
}