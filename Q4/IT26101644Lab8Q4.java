import java.util.Scanner;

public class IT26101644Lab8Q4{

	public static void main(String[] args){

		int[] studentsArray = new int[8];
		int studentCount = 0;
		int userInput;
		int searchID;
		boolean found = false;

		//Scanner object
		Scanner input = new Scanner(System.in);

		//Capture Student IDs
		while (studentCount < 8){
			System.out.print("Enter Student ID for Student " + (studentCount + 1) + ": ");
			userInput = input.nextInt();

			if (userInput > 0){
				studentsArray[studentCount] = userInput;
				studentCount++;
			}
			else {
				System.out.println("Error: Please Enter ONLY Positive Numbers");
			}
		}

		//Search for a Student ID
		System.out.print("\nEnter a Student ID to Search: ");
		searchID = input.nextInt();

		for (int count = 0; count < studentsArray.length; count++){
			if (studentsArray[count] == searchID){
				found = true;
			}
		}

		if (found){
			System.out.println("\nStudent is Available");
		}
		else {
			System.out.println("\nStudent is Not Available");
		}

	}
}
