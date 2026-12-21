
import java.util.Scanner;

public class fuelCost {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Distance (km): ");
        double distance = sc.nextDouble();

        System.out.print("Enter Mileage (km/L): ");
        double mileage = sc.nextDouble();

        System.out.print("Enter Petrol Price (Rs/L): ");
        double price = sc.nextDouble();

        System.out.print("Enter Number of Friends: ");
        int friends = sc.nextInt();

        double fuel = distance / mileage;
        double totalCost = fuel * price;
        double share = totalCost / friends;

        System.out.println("Fuel Needed: " + fuel + " L");
        System.out.println("Total Fuel Cost: Rs " + totalCost);
        System.out.println("Share Per Head: Rs " + share);

        sc.close();
    }
}
