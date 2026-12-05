import java.util.Scanner;
public class IT26102536Lab8Q4 {
	public static void main(String[] args) {
		
		//Create Scanner Class
		Scanner input = new Scanner(System.in);
		
		//declare arrays and variables
		int studentArray[] = new int[8];
		int i;
		int ID_result;
		boolean found = false;
		
		
		
		
		//get user inputs
		for (i=0; i<studentArray.length; i++) {
			System.out.print("Enter Student ID for Student " +(i+1)+ ": ");
			studentArray[i] = input.nextInt();
			
			if(studentArray[i]<=0) {
				System.out.println("Error: Please Enter ONLY Positive Numbers");
				i--;
				continue;
			}
		}
		System.out.println(" ");
		System.out.print("Enter a Student ID to Search: ");
		ID_result = input.nextInt();
		
		
		for (i=0; i<studentArray.length; i++) {
			if (ID_result == studentArray[i]) {
				found = true;
			}
		
		}
		if (found) {
			System.out.println("Student is Available");
		}
		else {
			System.out.println("Student is Not Available");
		
			
		}
			
		
	}
}