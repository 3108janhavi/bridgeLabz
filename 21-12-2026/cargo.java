
import java.util.Scanner;

public class cargo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Zone (N/S/E/W): ");
        char zone = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Weight: ");
        double weight = sc.nextDouble();

        System.out.print("Is Hazardous (true/false): ");
        boolean hazardous = sc.nextBoolean();

        System.out.print("Is Priority (true/false): ");
        boolean priority = sc.nextBoolean();

        double rate = 0;

        if (zone == 'N') {
            rate = 12;
        }
        else if (zone == 'S') {
            rate = 15;
        }
        else if (zone == 'E') {
            rate = 18;
        }
        else if (zone == 'W') {
            rate = 14;
        }

        double baseCharge = weight * rate;

        double heavyFee = 0;
        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        double hazardFee = 0;
        if (hazardous) {
            hazardFee = 500;
        }

        double total = baseCharge + heavyFee + hazardFee;

        if (priority) {
            total = total * 1.25;
        }

        System.out.println("Zone Base Charge : Rs " + baseCharge);
        System.out.println("Heavy Fee (10%) : Rs " + heavyFee);
        System.out.println("Hazard Escort Fee : Rs " + hazardFee);
        System.out.println("Priority Total : Rs " + total);

        sc.close();
    }
}
