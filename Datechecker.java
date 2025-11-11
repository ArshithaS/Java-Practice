package training;
import java.util.Scanner;
public class Datechecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Date: ");
		int date = sc.nextInt();
		System.out.println("Enter Month: ");
		int month = sc.nextInt();
		System.out.println("Enter year: ");
		int year = sc.nextInt();
		if(date>0 && date<=31 && month>0 && month<=12 && year>0) {
			if(date<=31 && month==1 || month==3||month==5||month==7||month==8||month==10||month==12) {
				System.out.println("Valid Date.");
			}
			
			else if(date<=30 && month==4||month==6||month==9||month==11) {
				System.out.println("Valid Date.");
			}
			
			else if(date==29 && month==2) {
				if(year % 4 == 0 && year%100!=0 || year % 400 == 0) {
					System.out.println("Valid and this is leap year.");
				}
				else {
					System.out.println("Invalid and this is not a leap year.");
				}
			}
			else if(date<=28 && month==2) {
				System.out.println("Valid Date.");
			}
			else {
				System.out.println("Invalid Date.");
			}
		}
		else {
			System.out.println("Invalid Date.");
		}
		}

}
