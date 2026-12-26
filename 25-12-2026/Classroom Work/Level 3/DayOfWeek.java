public class DayOfWeek {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Please provide exactly three command-line arguments: month day year.");
            return;
        }

        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        if (y < 1 || m < 1 || m > 12 || d < 1) {
            System.out.println("Invalid date entered.");
            return;
        }

        boolean isLeapYear = (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
        int maxDays = 31;

        if (m == 4 || m == 6 || m == 9 || m == 11) {
            maxDays = 30;
        } else if (m == 2) {
            if (isLeapYear) {
                maxDays = 29;
            } else {
                maxDays = 28;
            }
        }

        if (d > maxDays) {
            System.out.println("Invalid date entered.");
            return;
        }

        int y0 = y - (14 - m) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        int d0 = (d + x + 31 * m0 / 12) % 7;

        String dayName = "";
        switch (d0) {
            case 0:
                dayName = "Sunday";
                break;
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            default:
                dayName = "Unknown";
                break;
        }

        System.out.println("Day of week number: " + d0);
        System.out.println("Day of week: " + dayName);
    }
}
