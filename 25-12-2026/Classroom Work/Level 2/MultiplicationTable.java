import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int startMultiplier = 6;
        int endMultiplier = 9;

        System.out.println("Enter a number:");
        int number = scanner.nextInt();

        for (int multiplier = startMultiplier; multiplier <= endMultiplier; multiplier++) {
            int product = number * multiplier;
            System.out.println(number + " * " + multiplier + " = " + product);
        }

        scanner.close();
    }
}
