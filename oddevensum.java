package training;
import java.util.Scanner;
public class oddevensum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size: ");
		int arrsize=sc.nextInt();
		int oddsum=0, evensum=0;
		int[] arr=new int[arrsize];
		for(int i=0;i<arrsize;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arrsize;i++) {
			int res=arr[i];
			if(res%2==0) {
				evensum+=res;
			}
			else {
				oddsum+=res;
			}
		}
		System.out.println("Sum of even numbers: " +evensum);
		System.out.println("Sum of odd numbers: " +oddsum);
	}
}
