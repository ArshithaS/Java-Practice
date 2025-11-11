package ltimindtree;
import java.util.Scanner;
public class Grosssalary {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Employee's salary: ");
		int salary=sc.nextInt();
		double hra = (salary * 0.2);
		double da = (salary * 0.4);
		double gross= (salary + hra+ da);
		if(gross>50000) {
			double tax=(gross*0.1);
			double netsalary= gross-tax;
			System.out.println("HRA Amt: "+hra);
			System.out.println("DA Amt: "+da);
			System.out.println("Gross salary: "+gross);
			System.out.println("Tax : "+tax);
			System.out.println("Net Salary is: "+netsalary);
			
		}
		else {
			System.out.println("No tax or deduction applied");
			System.out.println("Net Salary is: "+gross);


			
		}
		
	
		
	}

}
