import java.util.Scanner;

public class SumComparisonFor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a natural number:");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("The number " + number + " is not a natural number.");
        } else {
            int formulaSum = number * (number + 1) / 2;
            int forSum = 0;

            for (int counter = 1; counter <= number; counter++) {
                forSum += counter;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using for loop: " + forSum);

            if (formulaSum == forSum) {
                System.out.println("Both results are equal.");
            } else {
                System.out.println("The results are not equal.");
            }
        }

        scanner.close();
    }
}
