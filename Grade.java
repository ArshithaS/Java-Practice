package ltimindtree;
import java.util.Scanner;
public class Grade {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int sum=0;
		int marks[] = new int[5];
		System.out.println("Enter 5 marks subject:");
		for(int i=0;i<5;i++) {
			marks[i]=sc.nextInt();
			sum+=marks[i];
		}
		double avg=sum/5.0;
		System.out.println("Sum is: "+sum);
		System.out.println("Avg is: "+avg);
		if(avg>=90) {
			System.out.println("A");
		}
		else if(80<=avg) {
			System.out.println("B");

		}
		else if(70<=avg) {
			System.out.println("C");

		}
		else {
			System.out.println("D");

		}
	}

}
