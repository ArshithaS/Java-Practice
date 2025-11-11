package training;
import java.util.Scanner;
public class HollowBox {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        int R = sc.nextInt();
        int C = sc.nextInt();

        // Loop through rows
        for (int i = 1; i <= R; i++) {
            // Loop through columns
            for (int j = 1; j <= C; j++) {
                // Print * if we are at border (first row, last row, first col, last col)
                if (i == 1 || i == R || j == 1 || j == C) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(); // Move to next line after each row
        }
    }

}
