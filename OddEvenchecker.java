package training;
import java.util.Scanner;

public class OddEvenchecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int oddcount = 0;
        int evencount = 0;
        int num = sc.nextInt();
        for (int i = num; i >= 0; i--) {
            if (i % 2 == 0) {
                evencount++;
            } else {
                oddcount++;
            }
        }
        System.out.println("Odd Count = " + oddcount);
        System.out.println("Even Count = " + evencount);

        sc.close();
    }
}
