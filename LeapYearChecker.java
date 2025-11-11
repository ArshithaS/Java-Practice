package training;
import java.util.Scanner;
public class LeapYearChecker {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input year
        System.out.print("Enter a year: ");
        int year = sc.nextInt();

        // Leap year condition
        if (year % 400 == 0) {
            System.out.println(year + " is a Leap Year (divisible by 400).");
        } else if (year % 100 == 0) {
            System.out.println(year + " is NOT a Leap Year (divisible by 100 but not 400).");
        } else if (year % 4 == 0) {
            System.out.println(year + " is a Leap Year (divisible by 4 but not by 100).");
        } else {
            System.out.println(year + " is NOT a Leap Year.");
        }

        sc.close();
    }
}


