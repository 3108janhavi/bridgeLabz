
public class sumofDiagonals {
    public static void main(String[] args) {

        int[][] arr = {
                {10, 20, 30},
                {40, 50, 60},
                {70, 80, 90}
        };
        int first = 0;
        int second = 0;
        for (int i = 0; i < 3; i++) {
            first = first + arr[i][i];
            second = second + arr[i][2 - i];
        }
        System.out.println("Primary Diagonal: " + first);
        System.out.println("Secondary Diagonal: " + second);
    }
}
