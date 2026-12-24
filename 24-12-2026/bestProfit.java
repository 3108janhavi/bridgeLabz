
import java.util.Scanner;

public class bestProfit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[8];

        System.out.println("Enter profit/loss for 8 days:");
        for (int i = 0; i < 8; i++) {
            arr[i] = sc.nextInt();
        }
        int current = arr[0];
        int max = arr[0];
        for (int i = 1; i < 8; i++) {
            current = Math.max(arr[i], current + arr[i]);
            max = Math.max(max, current);
        }
        System.out.println("Best Unbroken Streak Total: " + max);

        sc.close();
    }
}
