import java.util.Scanner;

public class NumberArraySum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;

        while (true) {
            if (index == numbers.length) {
                System.out.println("Array is full.");
                break;
            }

            System.out.println("Enter a positive number (0 or negative to stop):");
            double input = scanner.nextDouble();

            if (input <= 0) {
                break;
            }

            numbers[index] = input;
            index++;
        }

        System.out.println("Entered numbers:");
        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total = total + numbers[i];
        }

        System.out.println("Sum of entered numbers: " + total);

        scanner.close();
    }
}
