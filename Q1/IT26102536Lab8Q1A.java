import java.util.Scanner;
public class IT26102536Lab8Q1A {
	public static void main(String[] args) {
	
		//create Scanner class
		Scanner input = new Scanner(System.in);
	
		//declare arrays
		int myArray[] = new int[5];
	
		System.out.println("Enter 5 Numbers:");
	
		for (int i=0; i<5; i++) {
			System.out.print("Enter Number " +(i+1)+": ");
			myArray[i] = input.nextInt();	
		}
		
		System.out.println(" ");
		
		System.out.println("Array in Reversr Order: ");
		
		for (int i=4; i>=0; i--) {
			System.out.print(myArray[i]+ " ");
		}
			
	}
}