import java.util.*;
import java.lang.*;

public class Rotate {
    void rotatek(int[] arr, int[] arr2, int k, int n) {
        int j = 0;

        for (int i = k; i < n; i++) {
            arr2[j++] = arr[i];
        }
        for (int i = 0; i < k; i++) {
            arr2[j++] = arr[i];
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr2[i] + " ");
        }
    }

    public static void main(String[] str) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the size:");
        int n = scan.nextInt();
        int[] arr = new int[n];
        int[] arr2 = new int[n];
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }
        System.out.println("Enter the k value");
        int k = scan.nextInt();
        Rotate obj = new Rotate();
        obj.rotatek(arr, arr2, k, n);

    }

}