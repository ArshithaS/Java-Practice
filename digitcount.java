package training;
import java.util.Scanner;
public class digitcount {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		boolean result=checkArmstrong(num);
		if(result==true) {
			System.out.println(num+" is Armstrong");
		}
		else {
			System.out.println(num+ " is not Armstrong");
		}
		
public static int getdigitcount(int num) {
	int digitcount=0;
	while(num!=0) {
		digitcount++;
		num=num/10;
	}
	return digitcount;
}
	
private static boolean checkArmstrong(int num) {
	int temp=num;
	int sum=0;
	int count=getdigitcount(num);
	while(num!=0) {
		int lastdigit=num%10;
		int totalvalue=getvalue(lastdigit,count);
		sum+=totalvalue;
	}
	return false;

}
	}
}
