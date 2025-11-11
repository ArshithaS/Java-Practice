package training;
import java.util.Scanner;
public class Stringtochar {
	public static void main(String[] args) {
		String x ="He789llo456Wor5678ld";
		int sum=0;
		for(char c:x.toCharArray()) {
			if(c>'0' && c<='9') {
			sum+=c-'0';
		}
		System.out.println(sum);
	}

}
}
