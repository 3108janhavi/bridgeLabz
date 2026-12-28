public class WaterSupplyBill {
    public static void main(String[] args) {
        int usage = 65;
        double usageCharge = 0.0;

        if (usage <= 10) {
            usageCharge = usage * 12.0;
        } else if (usage <= 25) {
            usageCharge = (10 * 12.0) + ((usage - 10) * 20.0);
        } else if (usage <= 50) {
            usageCharge = (10 * 12.0) + (15 * 20.0) + ((usage - 25) * 30.0);
        } else {
            usageCharge = (10 * 12.0) + (15 * 20.0) + (25 * 30.0) + ((usage - 50) * 40.0);
        }

        double levy = 0.0;
        double rebate = 0.0;
        double total = usageCharge;

        if (usage > 50) {
            levy = usageCharge * 0.12;
            total = usageCharge + levy;
        } else if (usage <= 10) {
            rebate = usageCharge * 0.05;
            total = usageCharge - rebate;
        }

        System.out.println("Usage: " + usage + " kL");
        System.out.println("Usage Charge: Rs " + formatTwoDecimals(usageCharge));
        if (levy > 0) {
            System.out.println("Levy (12%): Rs " + formatTwoDecimals(levy));
        } else if (rebate > 0) {
            System.out.println("Rebate (5%): Rs " + formatTwoDecimals(rebate));
        }
        System.out.println("Total: Rs " + formatTwoDecimals(total));
    }

    public static String formatTwoDecimals(double amount) {
        long paise = Math.round(amount * 100.0);
        long rupees = paise / 100;
        long remainingPaise = paise % 100;
        if (remainingPaise < 10) {
            return rupees + ".0" + remainingPaise;
        }
        return rupees + "." + remainingPaise;
    }
}
