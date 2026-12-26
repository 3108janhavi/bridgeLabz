import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter weight in kilograms:");
        double weight = scanner.nextDouble();

        System.out.println("Enter height in centimetres:");
        double heightInCentimeters = scanner.nextDouble();

        if (weight <= 0 || heightInCentimeters <= 0) {
            System.out.println("Weight and height must be positive values.");
        } else {
            double heightInMeters = heightInCentimeters / 100.0;
            double bmi = weight / (heightInMeters * heightInMeters);
            String status;

            if (bmi <= 18.4) {
                status = "Underweight";
            } else if (bmi < 25.0) {
                status = "Normal";
            } else if (bmi < 40.0) {
                status = "Overweight";
            } else {
                status = "Obese";
            }

            System.out.println("BMI: " + bmi);
            System.out.println("Status: " + status);
        }

        scanner.close();
    }
}
