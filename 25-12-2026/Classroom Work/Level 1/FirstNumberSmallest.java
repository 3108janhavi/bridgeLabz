import java.util.Scanner;

public class FirstNumberSmallest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number:");
        int firstNumber = scanner.nextInt();

        System.out.println("Enter the second number:");
        int secondNumber = scanner.nextInt();

        System.out.println("Enter the third number:");
        int thirdNumber = scanner.nextInt();

        boolean isFirstSmallest = (firstNumber < secondNumber && firstNumber < thirdNumber);
        System.out.println("Is the first number the smallest? " + isFirstSmallest);

        scanner.close();
    }
}
