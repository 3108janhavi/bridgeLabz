
import java.util.Scanner;
import java.util.Arrays;

public class SpiralClockwise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[3][3];
        int[] result = new int[9];
        System.out.println("Enter 9 elements:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int top = 0, bottom = 2, left = 0, right = 2;
        int index = 0;

        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++)
                result[index++] = arr[top][i];
            top++;
            for (int i = top; i <= bottom; i++)
                result[index++] = arr[i][right];
            right--;
            for (int i = right; i >= left; i--)
                result[index++] = arr[bottom][i];
            bottom--;
            for (int i = bottom; i >= top; i--)
                result[index++] = arr[i][left];
            left++;
        }
        System.out.println("Spiral Order: " + Arrays.toString(result));

        sc.close();
    }
}
