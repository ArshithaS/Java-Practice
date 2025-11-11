package training;
import java.util.Scanner;
public class Starnum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter row:");
        int x = sc.nextInt();

        for(int i = 1; i <= x; i++){               
            
            for(int j = 1; j <= x - i + 1; j++){
                System.out.print(j + " ");
            }
            
            for(int k = 1; k <= i; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
