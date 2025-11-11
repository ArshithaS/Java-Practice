package ltimindtree;
import java.util.Scanner;
public class Libraryfine {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no.of days delayed: ");
		int delay=sc.nextInt();
		int fine=0;
		if(delay>=5) {
			fine= delay*1;
		}
		else if(delay<=10) {
			fine = ((5*1) +((delay-5) * 2));
		}
		else {
			fine = ((5*1) +(5*2) + ((delay-10) * 5));
		}
		System.out.println("Your fine is: "+fine);
		
		
	}
	

}
