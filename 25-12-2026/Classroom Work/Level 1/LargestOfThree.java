import java.util.Scanner;

public class LargestOfThree {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number:");
        int firstNumber = scanner.nextInt();

        System.out.println("Enter the second number:");
        int secondNumber = scanner.nextInt();

        System.out.println("Enter the third number:");
        int thirdNumber = scanner.nextInt();

        if (firstNumber >= secondNumber && firstNumber >= thirdNumber) {
            System.out.println("The first number (" + firstNumber + ") is the largest.");
        } else if (secondNumber >= firstNumber && secondNumber >= thirdNumber) {
            System.out.println("The second number (" + secondNumber + ") is the largest.");
        } else {
            System.out.println("The third number (" + thirdNumber + ") is the largest.");
        }

        scanner.close();
    }
}
