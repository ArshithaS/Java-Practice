package ltimindtree;
import java.util.Scanner;
public class Balance {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("The account balance is: ");
		int balance=sc.nextInt();
		System.out.println("The withdrawal amount is:" );
		int amt=sc.nextInt();
		if(amt>balance) {
			System.out.println("Insufficient Blance");
		}
		else if(amt%100==0) {
			balance-=amt;
			System.out.println("The balance amt after withdrawal is: "+balance);
		}
		else {
			System.out.println("Not divisible by 100");
		}
	}

}
