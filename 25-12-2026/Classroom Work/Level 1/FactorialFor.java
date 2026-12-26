import java.util.Scanner;

public class FactorialFor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a non-negative integer:");
        int number = scanner.nextInt();

        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long factorial = 1;

            for (int counter = 1; counter <= number; counter++) {
                factorial *= counter;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        }

        scanner.close();
    }
}
