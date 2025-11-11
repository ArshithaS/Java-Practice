package ltimindtree;
import java.util.Scanner;
public class Sumofdigits {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 5 digit number: ");
		int num =sc.nextInt();
		int temp = num;
		int sum=0;
		while(temp!=0) {
			int digit = temp%10;
			sum+=digit;
			temp=temp/10;
		}
		System.out.println("The sum of digits " +num+ " is " +sum);
		sc.close();
		
		
	
	}

}
