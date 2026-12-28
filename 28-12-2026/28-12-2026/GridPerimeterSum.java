public class GridPerimeterSum {
    public static void main(String[] args) {
        int[][] grid = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };

        int rows = grid.length;
        int cols = grid[0].length;
        int outerBorderSum = 0;
        int interiorSum = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (i == 0 || i == rows - 1 || j == 0 || j == cols - 1) {
                    outerBorderSum = outerBorderSum + grid[i][j];
                } else {
                    interiorSum = interiorSum + grid[i][j];
                }
            }
        }

        System.out.println("Outer Border Sum: " + outerBorderSum);
        System.out.println("Interior Sum: " + interiorSum);
    }
}
