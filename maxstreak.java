import java.util.*;

public class Main {
    public static int findStarting(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return i + 1;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int j = findStarting(arr);
        int count = 1;
        int max = 1;

        for (int i = j; i < n - 1; i++) {
            if (arr[i] < arr[i + 1]) {
                count++;
                if (count > max) {
                    max = count;
                }
            } else {
                count = 1;
            }
        }

        System.out.println(max);
    }
}