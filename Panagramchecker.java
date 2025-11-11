package training;
import java.util.Scanner;
public class Panagramchecker {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String: ");
		String input=sc.nextLine();
		boolean result=checkpanagram(input);
		if(result==true) {
			System.out.println("Yes Panagram");
		}
		else {
			System.out.println("Not a Pangram");
		}
	}
	private static boolean checkpanagram(String x) {
		boolean[] freq=new boolean[26];
		x=x.toLowerCase();
		// the quick brown fox jump over the lazy dog
		for(char c:x.toCharArray()) {
			if(c>='a' && c<='z') {
			int i=c-97; //array starts from 0
			freq[i]=true;
		}
		}
		for(boolean b:freq) {
			if(b==false) return false;
		}
		return true;
	}

}
