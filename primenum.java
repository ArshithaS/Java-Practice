package ltimindtree;
import java.util.Scanner;
public class primenum {
	public static void main(String[] args) {
		System.out.println("Enter a number: ");
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		if(checkprime(num)) {
			System.out.println(num+ "is prime number");
		}
		else {
			System.out.println(num+ "is not a prime number");
		}
		
	}

	private static boolean checkprime(int num) {
		// TODO Auto-generated method stub
		if(num<=1) {
			return false;
		}
		if(num==2) {
		return true;
		}
		int count=0;
		for(int i=2;i<=Math.sqrt(num);i++) {
			if(num%i==0) {
				return false;
			}
			count++;
			System.out.println(count);
		}
		return true;
	}

}
