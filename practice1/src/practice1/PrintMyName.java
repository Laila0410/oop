package practice1;
import java.util.Scanner;

public class PrintMyName {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
      
        String name = scanner.nextLine();
        String line = "-".repeat(name.length());
        
        System.out.println("+" + line + "+");
        System.out.println("|" + name + "|");
        System.out.println("+" + line + "+");
        //scanner.close();
    }      
}
