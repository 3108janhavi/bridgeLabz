import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number:");
        int number = scanner.nextInt();

        int[] results = new int[10];

        for (int i = 1; i <= results.length; i++) {
            results[i - 1] = number * i;
        }

        for (int i = 1; i <= results.length; i++) {
            System.out.println(number + " * " + i + " = " + results[i - 1]);
        }

        scanner.close();
    }
}
