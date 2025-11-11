package ltimindtree;
import java.util.Scanner;
public class Boxstar {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int x= sc.nextInt();
		//input-number of rows
		for(int i=1;i<=x;i++) {
			for(int j=1;j<=x;j++) {
				if(i==1||i==x||j==1||j==x) {
					System.out.print("*");
				}
				else {
				System.out.print(" ");
				}
			}
			System.out.println();
		}
		sc.close();
	}

}
