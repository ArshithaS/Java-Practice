package training;
import java.util.Scanner;
public class Numberpattern {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int x= sc.nextInt();
		//input-number of rows
		for(int i=1;i<=x;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(i+ " ");
			}
			System.out.println();
		}
	}

}
