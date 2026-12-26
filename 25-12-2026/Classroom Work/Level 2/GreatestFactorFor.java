import java.util.Scanner;

public class GreatestFactorFor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a positive integer:");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a valid positive integer.");
        } else if (number == 1) {
            System.out.println("1 has no factor other than itself.");
        } else {
            int greatestFactor = 1;

            for (int counter = number - 1; counter >= 1; counter--) {
                int remainder = number % counter;
                if (remainder == 0) {
                    greatestFactor = counter;
                    break;
                }
            }

            System.out.println("The greatest factor of " + number + " other than itself is: " + greatestFactor);
        }

        scanner.close();
    }
}
