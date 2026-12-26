import java.util.Scanner;

public class OddEvenNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int startNumber = 1;

        System.out.println("Enter a natural number:");
        int limitNumber = scanner.nextInt();

        if (limitNumber < startNumber) {
            System.out.println("Please enter a valid natural number (1 or greater).");
        } else {
            for (int currentNumber = startNumber; currentNumber <= limitNumber; currentNumber++) {
                int remainder = currentNumber % 2;
                if (remainder == 0) {
                    System.out.println(currentNumber + " is even");
                } else {
                    System.out.println(currentNumber + " is odd");
                }
            }
        }

        scanner.close();
    }
}
