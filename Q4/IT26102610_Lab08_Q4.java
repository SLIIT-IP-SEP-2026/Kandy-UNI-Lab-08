
import java.util.Scanner;

public class IT26102610_Lab08_Q4 {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int studentsArray[] = new int[8];

        int i = 0;

        while (i < 8) {

            System.out.print("Enter Student ID for Student " + (i + 1) + ": ");
            int id = sc.nextInt();

            if (id > 0) {
                studentsArray[i] = id;
                i++;
            } else {
                System.out.println("Error: Please Enter ONLY Positive Numbers");
            }
        }

        System.out.print("\nEnter a Student ID to Search: ");
        int searchID = sc.nextInt();

        boolean found = false;

        for (int j = 0; j < 8; j++) {

            if (studentsArray[j] == searchID) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("\nStudent is Available");
        } else {
            System.out.println("\nStudent is Not Available");
        }

        sc.close();
    }
}
