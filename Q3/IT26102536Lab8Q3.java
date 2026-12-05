import java.util.Scanner;
public class IT26102536Lab8Q3 {
	public static void main(String[] args) {
	
		//create Scanner class
		Scanner input = new Scanner(System.in);
	
		//declare arrays and variables
		int number[] = new int[6];
		int max = number[0];
		int i;
		
		//get user inputs
		
		for (i=0; i<number.length; i++) {
			System.out.print("Enter a positive number (" +(i+1)+ "/6): ");
			number[i] = input.nextInt();
						
			if (number[i]>max) {    //maximum number calculation
				max = number[i]; 
			}
			
			if(number[i]<=0) {
				System.out.println("Error: Please Enter ONLY Positive Numbers");
				i--;
				continue;
			}
		}
		
		System.out.println("\nArray Contents:");
		for (i=0; i<number.length; i++) {
			System.out.print(number[i]+ "  ");
		}
		
		
		System.out.println(" ");
		System.out.print("The Maximum Number Entered: " +max);
		
		
		
		
	}
}
			
		
		
		
			
		
		
		