import java.util.Scanner;

public class YoungestTallestFriend {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String firstFriend = "Amar";
        String secondFriend = "Akbar";
        String thirdFriend = "Anthony";

        System.out.println("Enter age of " + firstFriend + ":");
        int amarAge = scanner.nextInt();
        System.out.println("Enter height of " + firstFriend + ":");
        double amarHeight = scanner.nextDouble();

        System.out.println("Enter age of " + secondFriend + ":");
        int akbarAge = scanner.nextInt();
        System.out.println("Enter height of " + secondFriend + ":");
        double akbarHeight = scanner.nextDouble();

        System.out.println("Enter age of " + thirdFriend + ":");
        int anthonyAge = scanner.nextInt();
        System.out.println("Enter height of " + thirdFriend + ":");
        double anthonyHeight = scanner.nextDouble();

        if (amarAge <= 0 || akbarAge <= 0 || anthonyAge <= 0
                || amarHeight <= 0 || akbarHeight <= 0 || anthonyHeight <= 0) {
            System.out.println("Ages and heights must be positive values.");
        } else {
            int youngestAge = amarAge;
            if (akbarAge < youngestAge) {
                youngestAge = akbarAge;
            }
            if (anthonyAge < youngestAge) {
                youngestAge = anthonyAge;
            }

            String youngestNames = "";
            if (amarAge == youngestAge) {
                youngestNames = firstFriend;
            }
            if (akbarAge == youngestAge) {
                if (youngestNames.equals("")) {
                    youngestNames = secondFriend;
                } else {
                    youngestNames = youngestNames + ", " + secondFriend;
                }
            }
            if (anthonyAge == youngestAge) {
                if (youngestNames.equals("")) {
                    youngestNames = thirdFriend;
                } else {
                    youngestNames = youngestNames + ", " + thirdFriend;
                }
            }

            double tallestHeight = amarHeight;
            if (akbarHeight > tallestHeight) {
                tallestHeight = akbarHeight;
            }
            if (anthonyHeight > tallestHeight) {
                tallestHeight = anthonyHeight;
            }

            String tallestNames = "";
            if (amarHeight == tallestHeight) {
                tallestNames = firstFriend;
            }
            if (akbarHeight == tallestHeight) {
                if (tallestNames.equals("")) {
                    tallestNames = secondFriend;
                } else {
                    tallestNames = tallestNames + ", " + secondFriend;
                }
            }
            if (anthonyHeight == tallestHeight) {
                if (tallestNames.equals("")) {
                    tallestNames = thirdFriend;
                } else {
                    tallestNames = tallestNames + ", " + thirdFriend;
                }
            }

            System.out.println("Youngest friend(s): " + youngestNames + " (Age: " + youngestAge + ")");
            System.out.println("Tallest friend(s): " + tallestNames + " (Height: " + tallestHeight + ")");
        }

        scanner.close();
    }
}
