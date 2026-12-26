import java.util.Scanner;

public class GreatestFactorWhile {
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
            int counter = number - 1;

            while (counter >= 1) {
                int remainder = number % counter;
                if (remainder == 0) {
                    greatestFactor = counter;
                    break;
                }
                counter--;
            }

            System.out.println("The greatest factor of " + number + " other than itself is: " + greatestFactor);
        }

        scanner.close();
    }
}
