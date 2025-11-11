package ltimindtree1;
import java.util.Scanner;
public class Trainticket {
	public static void main(String[] args) {
		int Chennai= 400;
		int Mumbai = 800;
		int Delhi = 500;
		int Bengaluru = 900;
		int kolkata =2500;
		int a= 0,b=0,c=0,d=0,e=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Chennai= 400;Mumbai = 800;Delhi = 500Bengaluru = 900;kolkata =2500");
		System.out.println("Enter no of places you travel: ");
		int places = sc.nextInt();
		for(int i=0;i<places;i++) {
			System.out.println("Enter the place to travel: ");
			int it=sc.nextInt();
			switch(it) {
			case 1:
				System.out.println("No of persons to Chennai : ");
				a =sc.nextInt();
				break;
			case 2:
				System.out.println("No of persons to Mumbai : ");
				b =sc.nextInt();
				break;
			case 3:
				System.out.println("No of persons to Delhi : ");
				c =sc.nextInt();
				break;
			case 4:
				System.out.println("No of persons to Bengaluru : ");
				d =sc.nextInt();
				break;
			case 5:
				System.out.println("No of persons to Kolkata : ");
				e =sc.nextInt();
				break;
			}
		}
		int tot=a*Chennai + b*Mumbai + c*Delhi + d*Bengaluru + e*kolkata;
			System.out.println("Total amount: "+tot);

		
	}
	
	

}
