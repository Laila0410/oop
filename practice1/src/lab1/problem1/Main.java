package lab1.problem1;
import java.util.Scanner ;
public class Main {
	public static void main(String[] args) {
	Data data = new Data(); // Analyzer create Data and call foe his method
	
	Scanner scanner = new Scanner(System.in);
		
    while(true){
			System.out.println("Enter number (Q to quit): ");			
			
			String input = scanner.nextLine().trim();
			if(input.equals("Q"))break;
			try {
				
				double value = Double.parseDouble(input); // try to convert it to double type
				data.add(value); // сан жазамыз, сразу data возвращаем	
			}catch(NumberFormatException e){
				System.out.println("Invalid string format: "); // типа если value neither char nor number, that mean we could not return data and it is invalid 
			}	
		
	}
	System.out.println("Average = " + data.getAverage());
	System.out.println("Maximum = " + data.getMax());
}
}
	// My Data are solving while Analyse ask the person