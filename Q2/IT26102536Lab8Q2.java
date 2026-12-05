import java.util.Scanner;
public class IT26102536Lab8Q2 {
	public static void main(String[] args) {
	
		//create Scanner class
		Scanner input = new Scanner(System.in);
	
		//declare arrays
		int A[] = {10, 20, 30, 40, 50};
		int B[] = {34, 67, 12, 89, 12};
		int C[] = new int[5];
		int i;
		
		
		
		System.out.println("\nA Array Contents:");
		for (i=0; i<5; i++) {			
			System.out.print(A[i]+ " ");
		}
		
		System.out.println(" ");	
		
		System.out.println("\nB Array Contents:");
		for (i=0; i<5; i++) {		
			System.out.print(B[i]+ " ");
		}
		
		System.out.println(" ");
		
		System.out.println("\nC Array Contents (A + B):");
		for (i=0; i<5; i++) {			
			C[i]=A[i]+B[i];	
			System.out.print(C[i]+ " ");
		} 

	}
}
		
		
		
		