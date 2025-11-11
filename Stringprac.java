package training;
import java.util.Scanner;
public class Stringprac {
	public static void main(String[] args) {
		String x ="He789llo456Wor5678ld";
		int sum=0;
		for(char c:x.toCharArray()) {
			sum=sum+c;
		}
		System.out.println(sum);
	}

}
