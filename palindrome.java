package training;
import java.util.Scanner;
public class palindrome {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any Number");
		int num=sc.nextInt();
		int rev=0;
		while(num!=0) {
			int lastdigit=num%10;
			rev=rev*10+lastdigit;
			num=num/10;
		}
		System.out.println(rev);
		}
public static boolean checkpalindrome(int num) {
	int result=getreverse(num);
	if(result==num) {
		return true;
	}
	else {
		return false;
	}
}
private static int getreverse(int num) {
	int rev=0;
	while(num!=0) {
		int lastdigit=num%10;
		rev=rev*10+lastdigit;
		num=num/10;
	}
	return rev;
}
}