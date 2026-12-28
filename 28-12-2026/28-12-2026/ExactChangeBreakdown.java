public class ExactChangeBreakdown {
    public static void main(String[] args) {
        int paid = 2000;
        int ticketFare = 637;
        int change = paid - ticketFare;

        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        int remaining = change;

        System.out.println("Paid: Rs " + paid);
        System.out.println("Ticket Fare: Rs " + ticketFare);
        System.out.println("Change: Rs " + change);
        System.out.print("Denominations: ");

        boolean firstPrinted = true;

        for (int i = 0; i < denominations.length; i++) {
            int count = remaining / denominations[i];
            if (count > 0) {
                if (!firstPrinted) {
                    System.out.print(", ");
                }
                System.out.print(denominations[i] + "x" + count);
                firstPrinted = false;
                remaining = remaining % denominations[i];
            }
        }

        System.out.println();
    }
}
