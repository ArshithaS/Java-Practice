package ltimindtree;
import java.util.Scanner;
public class Electricbill {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the units: ");
		int units = sc.nextInt();
		double bill = 0;
		if(units<=100) {
			bill= units * 1.5;
		}
		else if(units<=200) {
			 bill = ((100*1.5) + (units-100) * 2.5);
			
		}
		else {
			bill = ((100*1.5) + (100*2.5) + (units-200)*4);
		}
		
		System.out.println("The total current bill is: " +bill);
	}

}
