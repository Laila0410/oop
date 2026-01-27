package practice1;
import java.util.Scanner;
public class Palindrome{
	public static void main(String[] arg) {
	Scanner sc = new Scanner(System.in);
	String name	= sc.next();
	StringBuilder PolindName = new StringBuilder(name);
	PolindName.reverse();
	String t = PolindName.toString();
	if(name.equals(t)) {
		System.out.println(name + " is Palindrome");
	}else {
		System.out.println(name + " is not Palindrome");
	}
	}	
}