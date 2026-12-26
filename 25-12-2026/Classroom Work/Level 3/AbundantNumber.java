import java.util.Scanner;

public class AbundantNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a positive integer:");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a valid positive integer.");
        } else {
            int sumOfDivisors = 0;

            for (int divisor = 1; divisor < number; divisor++) {
                if (number % divisor == 0) {
                    sumOfDivisors = sumOfDivisors + divisor;
                }
            }

            if (sumOfDivisors > number) {
                System.out.println(number + " is an abundant number.");
            } else {
                System.out.println(number + " is not an abundant number.");
            }
        }

        scanner.close();
    }
}
