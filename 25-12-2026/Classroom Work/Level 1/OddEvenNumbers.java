import java.util.Scanner;

public class OddEvenNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a natural number:");
        int number = scanner.nextInt();

        if (number < 1) {
            System.out.println("Please enter a natural number greater than or equal to 1.");
        } else {
            for (int current = 1; current <= number; current++) {
                if (current % 2 == 0) {
                    System.out.println(current + " is even");
                } else {
                    System.out.println(current + " is odd");
                }
            }
        }

        scanner.close();
    }
}
