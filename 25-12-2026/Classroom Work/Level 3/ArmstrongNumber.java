import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter an integer:");
        int number = scanner.nextInt();
        int originalNumber = number;

        if (originalNumber < 0) {
            System.out.println(originalNumber + " is not an Armstrong number.");
        } else {
            int sum = 0;

            while (number != 0) {
                int digit = number % 10;
                sum = sum + (digit * digit * digit);
                number = number / 10;
            }

            if (sum == originalNumber) {
                System.out.println(originalNumber + " is an Armstrong number.");
            } else {
                System.out.println(originalNumber + " is not an Armstrong number.");
            }
        }

        scanner.close();
    }
}
