package training;
import java.util.Scanner;
public class WordCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Getting input from user
        System.out.println("Enter a sentence: ");
        String input = sc.nextLine();
        
        // Removing leading/trailing spaces
        input = input.trim();
        
        // Checking if the string is empty
        if (input.isEmpty()) {
            System.out.println(0);
        } else {
            // Splitting by one or more spaces
            String[] words = input.split("\\s+");
            System.out.println(words.length);
        }
        
        sc.close();
    }
}
