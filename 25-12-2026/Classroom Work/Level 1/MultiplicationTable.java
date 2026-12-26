import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number:");
        int number = scanner.nextInt();

        for (int multiplier = 6; multiplier <= 9; multiplier++) {
            int result = number * multiplier;
            System.out.println(number + " * " + multiplier + " = " + result);
        }

        scanner.close();
    }
}
