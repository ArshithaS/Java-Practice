package training;
import java.util.Scanner;
import java.util.Arrays;

public class Bubblesort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {50, 20, 90, 56, 64};
        int[] result = getSortedArray(arr);
        System.out.println(Arrays.toString(result));
    }

    private static int[] getSortedArray(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swap = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swap = true;
                }
            }
            System.out.println(Arrays.toString(arr));
            if (!swap) break;
        }
        return arr;
    }
}
