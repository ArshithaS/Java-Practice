package training;
import java.util.Arrays;
public class Mergearray {
	public static void main(String[] args) {
		int[] a={5,15,25,35};
        int[] b={10,20,30,40};
        int[] newarray= new int[a.length + b.length];
        for(int i=0;i<a.length;i++){
            newarray[i]=a[i];
        }
        for(int i=0;i<b.length;i++){
           newarray[i+a.length]=b[i];
        }
        System.out.println(Arrays.toString(newarray));
    }
	}

