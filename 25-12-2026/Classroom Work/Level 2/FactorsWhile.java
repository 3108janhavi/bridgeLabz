import java.util.Scanner;

public class FactorsWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a positive integer:");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a valid positive integer.");
        } else if (number == 1) {
            System.out.println("1 has no factors other than itself.");
        } else {
            int divisor = 1;
            System.out.println("Factors of " + number + " (excluding itself):");

            while (divisor < number) {
                int remainder = number % divisor;
                if (remainder == 0) {
                    System.out.println(divisor);
                }
                divisor++;
            }
        }

        scanner.close();
    }
}
