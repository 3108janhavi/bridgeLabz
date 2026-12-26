import java.util.Scanner;

public class FizzBuzzWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int fizzDivisor = 3;
        int buzzDivisor = 5;

        System.out.println("Enter a positive integer:");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a valid positive integer.");
        } else {
            int currentNumber = 1;

            while (currentNumber <= number) {
                boolean isMultipleOfThree = (currentNumber % fizzDivisor == 0);
                boolean isMultipleOfFive = (currentNumber % buzzDivisor == 0);

                if (isMultipleOfThree && isMultipleOfFive) {
                    System.out.println("FizzBuzz");
                } else if (isMultipleOfThree) {
                    System.out.println("Fizz");
                } else if (isMultipleOfFive) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(currentNumber);
                }

                currentNumber++;
            }
        }

        scanner.close();
    }
}
