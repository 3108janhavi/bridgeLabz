import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number:");
        double firstNumber = scanner.nextDouble();

        System.out.println("Enter the second number:");
        double secondNumber = scanner.nextDouble();

        System.out.println("Enter an operator (+, -, *, /):");
        String operator = scanner.next();

        switch (operator) {
            case "+":
                double sum = firstNumber + secondNumber;
                System.out.println("Result: " + sum);
                break;
            case "-":
                double difference = firstNumber - secondNumber;
                System.out.println("Result: " + difference);
                break;
            case "*":
                double product = firstNumber * secondNumber;
                System.out.println("Result: " + product);
                break;
            case "/":
                if (secondNumber == 0) {
                    System.out.println("Cannot divide by zero.");
                } else {
                    double quotient = firstNumber / secondNumber;
                    System.out.println("Result: " + quotient);
                }
                break;
            default:
                System.out.println("Invalid operator.");
                break;
        }

        scanner.close();
    }
}
