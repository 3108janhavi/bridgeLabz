import java.util.Scanner;

public class BMICalculatorUsing2DArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of persons:");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Number of persons must be positive.");
            scanner.close();
            return;
        }

        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        for (int i = 0; i < personData.length; i++) {
            System.out.println("Enter weight (in kg) for person " + (i + 1) + ":");
            double weight = scanner.nextDouble();

            System.out.println("Enter height (in metres) for person " + (i + 1) + ":");
            double height = scanner.nextDouble();

            if (weight <= 0 || height <= 0) {
                System.out.println("Please enter positive values for weight and height.");
                i--;
                continue;
            }

            personData[i][0] = weight;
            personData[i][1] = height;
            personData[i][2] = weight / (height * height);

            if (personData[i][2] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] < 25.0) {
                weightStatus[i] = "Normal";
            } else if (personData[i][2] < 40.0) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        for (int i = 0; i < personData.length; i++) {
            System.out.println("Person " + (i + 1) + ": Height = " + personData[i][1]
                    + " m, Weight = " + personData[i][0]
                    + " kg, BMI = " + personData[i][2]
                    + ", Status = " + weightStatus[i]);
        }

        scanner.close();
    }
}
