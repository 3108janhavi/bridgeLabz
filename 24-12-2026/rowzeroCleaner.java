
import java.util.Scanner;
import java.util.Arrays;

public class rowzeroCleaner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];
        boolean[] rows = new boolean[3];
        boolean[] cols = new boolean[3];

        System.out.println("Enter 9 elements:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();

                if (arr[i][j] == 0) {
                    rows[i] = true;
                    cols[j] = true;
                }
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (rows[i] || cols[j]) {
                    arr[i][j] = 0;
                }
            }
        }
        System.out.println("Updated Grid:");
        for (int i = 0; i < 3; i++) {
            System.out.println(Arrays.toString(arr[i]));
        }

        sc.close();
    }
}
