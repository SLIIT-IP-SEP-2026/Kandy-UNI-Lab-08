import java.util.Scanner;
public class IT26102536Lab8Q1B {
	public static void main(String[] args) {
	
		//create Scanner class
		Scanner input = new Scanner(System.in);
	
		//declare arrays
		int myArray[] = new int[5];
		int evenArray[] = new int[5];
		int j = 0;
		
	
	
		System.out.println("Enter 5 Numbers:");
	
		//get user inputs
		for (int i=0; i<5; i++) {
			System.out.print("Enter Number " +(i+1)+": ");
			myArray[i] = input.nextInt();	
			
			if (myArray[i]%2==0) { 		//even array calculation
				evenArray[j] =myArray[i];
				j++;
			}					
		}
		
		System.out.println(" ");
		
		System.out.println("myArray Contents: "); 		//print my array 
		
		for (int i=0; i<5; i++) {
			System.out.print(myArray[i]+ " ");
		}
		
		System.out.println(" ");
		
		System.out.println("\nevenArray Contents: "); 		//print even array 
		
		for (int i=0; i<5; i++) { 		
			System.out.print(evenArray[i]+ " ");			
		}
	}
}
			
		
					

		