
import java.util.Scanner;

public class eggCarton {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Total Eggs Collected: ");
        int eggs = sc.nextInt();

        int trays = eggs / 12;
        int leftover = eggs % 12;

        System.out.println("Total Eggs : " + eggs);
        System.out.println("Full Trays(12): " + trays);
        System.out.println("Leftover Eggs : " + leftover);

        sc.close();
    }
}
