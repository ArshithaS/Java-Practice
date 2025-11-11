package ltimindtree;
import java.util.Scanner;
public class Restaurantbilling {
	public static void main(String[] args) {
		int sandwidch= 75;
		int chapati = 80;
		int dosa = 50;
		int Naan = 90;
		int juice=35;
		int a= 0,b=0,c=0,d=0,e=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("1.sandwidch= 75; 2.chapati = 80; 3.dosa = 50; 4.Naan = 90; 5.juice=35;");
		System.out.println("Enter no of items you ordered: ");
		int items = sc.nextInt();
		for(int i=0;i<items;i++) {
			System.out.println("Enter the item no. which you want: ");
			int it=sc.nextInt();
			switch(it) {
			case 1:
				a =sc.nextInt();
				break;
			case 2:
				b =sc.nextInt();
				break;
			case 3:
				c =sc.nextInt();
				break;
			case 4:
				d =sc.nextInt();
				break;
			case 5:
				e =sc.nextInt();
				break;
			}
		}
		int tot=a*sandwidch +b*chapati +c*dosa +d*Naan +e*juice;
		if(tot>1000) {
			System.out.println("Total amount: "+tot);
			double dis = 0.1*tot;
			System.out.println("The discount is: "+dis);
			double bill = tot-dis;
			System.out.println("Amount to be paid: "+bill);
			
		}
		else {
			System.out.println("Amount to be paid: "+tot);

			
		}

		
	}
	

}
