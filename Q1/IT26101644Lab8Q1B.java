import java.util.Scanner;

public class IT26101644Lab8Q1B{

	public static void main(String[] args){

		int[] myArray = new int[5];
		int[] evenArray = new int[5];
		int evenCount = 0;

		//Scanner object
		Scanner input = new Scanner(System.in);

		//Capture inputs
		System.out.println("Enter 5 Numbers:");
		for (int count = 0; count < myArray.length; count++){
			System.out.print("Enter Number " + (count + 1) + ": ");
			myArray[count] = input.nextInt();
		}

		//Find even numbers and store them in evenArray
		for (int count = 0; count < myArray.length; count++){
			if (myArray[count] % 2 == 0){
				evenArray[evenCount] = myArray[count];
				evenCount++;
			}
		}

		//Print myArray
		System.out.println("\nmyArray Contents:");
		for (int count = 0; count < myArray.length; count++){
			System.out.print(myArray[count] + " ");
		}

		//Print evenArray
		System.out.println("\n\nevenArray Contents:");
		for (int count = 0; count < evenArray.length; count++){
			System.out.print(evenArray[count] + " ");
		}
		System.out.println();

	}
}
