
public class HollowDiamond {
    public static void main(String[] args) {
        int halfHeight = 4;
        int totalRows = 2 * halfHeight - 1;

        for (int i = 1; i <= totalRows; i++) {
            int row = i;

            if (i > halfHeight) {
                row = totalRows - i + 1;
            }

            for (int j = 1; j <= halfHeight - row; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= 2 * row - 1; j++) {
                if (j == 1 || j == 2 * row - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}
