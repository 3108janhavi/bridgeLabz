
import java.util.Scanner;

public class bakery {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of Bread Loaves: ");
        int loaves = sc.nextInt();
        System.out.print("Enter number of Butter Buns: ");
        int buns = sc.nextInt();

        double loafTotal = loaves * 40.00;
        double bunTotal = buns * 15.00;
        double bagFee = 5.00;
        double total = loafTotal + bunTotal + bagFee;


        System.out.println("Bread Loaves: Rs " + loafTotal);
        System.out.println("Butter Buns: Rs " + bunTotal);
        System.out.println("Carry Bag Fee: Rs " + bagFee);
        System.out.println("Total Payable: Rs " + total);

        sc.close();
    }
}
