import java.util.Scanner;

public class RocketCountdownWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the countdown starting number:");
        int counter = scanner.nextInt();

        if (counter < 1) {
            System.out.println("Please enter a number greater than or equal to 1.");
        } else {
            while (counter >= 1) {
                System.out.println(counter);
                counter--;
            }
            System.out.println("Liftoff!");
        }

        scanner.close();
    }
}
