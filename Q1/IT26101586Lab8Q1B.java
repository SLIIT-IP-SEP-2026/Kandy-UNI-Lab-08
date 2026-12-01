import java.util.Scanner;

public class IT26101586Lab8Q1B {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] myArray = new int[5];

        System.out.println("Enter 5 Numbers:");
        for (int i = 0; i < myArray.length; i++) {
            System.out.print("Enter Number " + (i + 1) + ": ");
            myArray[i] = input.nextInt();
        }

        int[] evenArray = new int[myArray.length];
        int evenCount = 0;
        for (int number : myArray) {
            if (number % 2 == 0) {
                evenArray[evenCount] = number;
                evenCount++;
            }
        }

        System.out.println("\nmyArray Contents:");
        printArray(myArray);
        System.out.println("\nevenArray Contents:");
        printArray(evenArray);
    }

    private static void printArray(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(numbers[i]);
        }
        System.out.println();
    }
}
