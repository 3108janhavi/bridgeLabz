
import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter room type (S/D/U): ");
        char room = sc.next().charAt(0);
        System.out.print("Enter number of nights: ");
        int nights = sc.nextInt();
        System.out.print("Is it peak season? (true/false): ");
        boolean peakSeason = sc.nextBoolean();
        System.out.print("Is it weekend? (true/false): ");
        boolean weekend = sc.nextBoolean();
        System.out.print("Do you want breakfast? (true/false): ");
        boolean breakfast = sc.nextBoolean();

        double rate = 0;
        if (room == 'S') {
            rate = 2500;
        } else if (room == 'D') {
            rate = 4000;
        } else if (room == 'U') {
            rate = 7000;
        } else {
            System.out.println("Invalid room type");
            sc.close();
            return;
        }
        if (peakSeason) {
            rate = rate + (rate * 25 / 100);
        }
        if (weekend) {
            rate = rate + 500;
        }
        if (breakfast) {
            rate = rate + 350;
        }
        double total = rate * nights;
        System.out.println("Nightly Rate: Rs " + rate);
        System.out.println(nights + "-Night Total: Rs " + total);

        sc.close();
    }
}
