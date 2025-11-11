package training;
import java.util.Scanner;
public class Numrev {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
			System.out.println("Enter the Number: ");
			int x= sc.nextInt();
			//input-number of rows
			for(int i=x;i>=1;i--) {
				for(int j=i;j>=1;j--) {
					System.out.print(i+ " ");
				}
				System.out.println();
			}
		}

	}



