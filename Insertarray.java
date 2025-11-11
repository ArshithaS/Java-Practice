package training;
import java.util.Scanner;
public class Insertarray {
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int[] arr= {20,50,40,80,90};
			System.out.println("Enter new element: ");
			int newelement=sc.nextInt();
			System.out.println("Enter Position");
			int pos =sc.nextInt();
			int[] resultarray=insertelement(pos,newelement,arr);
			//System.out.println(Arrays.toString(resultarray));
			for(int i=0;i<arr.length;i++) {
				System.out.println(arr[i]);
			}
		}
		
		private static int[] insertelement(int pos, int newelement, int[] arr ) {
			for(int i=0;i<arr.length;i++) {
				if((pos-1)==i) {
					arr[i]=newelement;
				}
			}
			return arr;
		}
		

	}


