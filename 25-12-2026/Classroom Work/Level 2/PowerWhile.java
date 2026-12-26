import java.util.Scanner;

public class PowerWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the base number:");
        int baseNumber = scanner.nextInt();

        System.out.println("Enter a non-negative exponent:");
        int power = scanner.nextInt();

        if (power < 0) {
            System.out.println("Please enter a non-negative integer for the power.");
        } else {
            long result = 1;
            int counter = 1;

            while (counter <= power) {
                result = result * baseNumber;
                counter++;
            }

            System.out.println(baseNumber + " raised to the power " + power + " is: " + result);
        }

        scanner.close();
    }
}
