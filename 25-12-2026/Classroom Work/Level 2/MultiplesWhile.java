import java.util.Scanner;

public class MultiplesWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int upperLimit = 100;

        System.out.println("Enter a positive integer:");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a valid positive integer.");
        } else if (number >= upperLimit) {
            System.out.println("No positive multiples of " + number + " exist below " + upperLimit + ".");
        } else {
            int currentValue = 1;
            System.out.println("Multiples of " + number + " below " + upperLimit + ":");

            while (currentValue < upperLimit) {
                int remainder = currentValue % number;
                if (remainder == 0) {
                    System.out.println(currentValue);
                }
                currentValue++;
            }
        }

        scanner.close();
    }
}
