import java.util.Scanner;

public class RocketCountdownFor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the countdown starting number:");
        int startValue = scanner.nextInt();

        if (startValue < 1) {
            System.out.println("Please enter a number greater than or equal to 1.");
        } else {
            for (int counter = startValue; counter >= 1; counter--) {
                System.out.println(counter);
            }
            System.out.println("Liftoff!");
        }

        scanner.close();
    }
}
