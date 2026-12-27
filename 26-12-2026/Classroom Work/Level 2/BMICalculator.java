import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of persons:");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Number of persons must be positive.");
            scanner.close();
            return;
        }

        double[] weights = new double[number];
        double[] heights = new double[number];
        double[] bmis = new double[number];
        String[] weightStatus = new String[number];

        for (int i = 0; i < number; i++) {
            System.out.println("Enter weight (in kg) for person " + (i + 1) + ":");
            double weight = scanner.nextDouble();

            System.out.println("Enter height (in metres) for person " + (i + 1) + ":");
            double height = scanner.nextDouble();

            if (weight <= 0 || height <= 0) {
                System.out.println("Weight and height must be positive values. Please re-enter.");
                i--;
                continue;
            }

            weights[i] = weight;
            heights[i] = height;
            bmis[i] = weight / (height * height);

            if (bmis[i] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (bmis[i] < 25.0) {
                weightStatus[i] = "Normal";
            } else if (bmis[i] < 40.0) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1) + ": Height = " + heights[i]
                    + " m, Weight = " + weights[i]
                    + " kg, BMI = " + bmis[i]
                    + ", Status = " + weightStatus[i]);
        }

        scanner.close();
    }
}
