package training;
import java.util.Scanner;
public class Staropp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int x= sc.nextInt();
		for(int i=1;i<=x;i++) {
			for(int j=i;j<x;j++) {
				System.out.print(" ");
			}
			System.out.println();
		}
			
		}

}
