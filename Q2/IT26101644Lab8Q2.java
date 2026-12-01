public class IT26101644Lab8Q2{

	public static void main(String[] args){

		int[] A = {10, 20, 30, 40, 50};
		int[] B = {34, 67, 12, 89, 12};
		int[] C = new int[5];

		//Calculate A + B and store in C
		for (int count = 0; count < C.length; count++){
			C[count] = A[count] + B[count];
		}

		//Print A
		System.out.println("A Array Contents:");
		for (int count = 0; count < A.length; count++){
			System.out.print(A[count] + " ");
		}

		//Print B
		System.out.println("\n\nB Array Contents:");
		for (int count = 0; count < B.length; count++){
			System.out.print(B[count] + " ");
		}

		//Print C
		System.out.println("\n\nC Array Contents (A + B):");
		for (int count = 0; count < C.length; count++){
			System.out.print(C[count] + " ");
		}
		System.out.println();

	}
}
