import java.util.Scanner;

public class IT26101586Lab8Q4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] studentsArray = new int[8];

        for (int i = 0; i < studentsArray.length; i++) {
            System.out.print("Enter Student ID for Student " + (i + 1) + ": ");
            int studentId = input.nextInt();
            while (studentId <= 0) {
                System.out.println("Error: Please Enter ONLY Positive Numbers");
                System.out.print("Enter Student ID for Student " + (i + 1) + ": ");
                studentId = input.nextInt();
            }
            studentsArray[i] = studentId;
        }

        System.out.print("\nEnter a Student ID to Search: ");
        int searchId = input.nextInt();
        boolean found = false;
        for (int studentId : studentsArray) {
            if (studentId == searchId) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Student is Available");
        } else {
            System.out.println("Student is Not Available");
        }
    }
}
