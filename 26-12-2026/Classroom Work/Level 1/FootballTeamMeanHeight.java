import java.util.Scanner;

public class FootballTeamMeanHeight {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] heights = new double[11];

        System.out.println("Enter the heights of " + heights.length + " football players:");
        for (int i = 0; i < heights.length; i++) {
            heights[i] = scanner.nextDouble();
        }

        double sum = 0.0;
        for (int i = 0; i < heights.length; i++) {
            sum = sum + heights[i];
        }

        double mean = sum / heights.length;
        System.out.println("Mean height of the football team: " + mean);

        scanner.close();
    }
}
