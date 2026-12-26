import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a positive integer:");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Invalid input. Please enter a positive integer greater than 0.");
        } else {
            int originalNumber = number;
            int sumOfDigits = 0;

            while (number != 0) {
                int digit = number % 10;
                sumOfDigits = sumOfDigits + digit;
                number = number / 10;
            }

            if (originalNumber % sumOfDigits == 0) {
                System.out.println(originalNumber + " is a Harshad number.");
            } else {
                System.out.println(originalNumber + " is not a Harshad number.");
            }
        }

        scanner.close();
    }
}
