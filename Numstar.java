package training;
import java.util.Scanner;
public class Numstar {
	public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter row:");
        int x = sc.nextInt();

        for(int i = 1; i <= x; i++){            
            for(int j = 1; j <= x - i; j++){    
                System.out.print("  ");         
            }
            for(int j = 1; j <= i; j++){        
                System.out.print("* ");
            }
            System.out.println();
        }
	}

}
