
import java.util.Scanner;
import java.util.Arrays;

public class gridClockwise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];
        System.out.println("Enter 9 elements:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = i + 1; j < 3; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3 / 2; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[i][2 - j];
                arr[i][2 - j] = temp;
            }
        }
        System.out.println("Rotated 90 Clockwise:");
        for (int i = 0; i < 3; i++) {
            System.out.println(Arrays.toString(arr[i]));
        }

        sc.close();
    }
}
