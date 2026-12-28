public class TrainArrivalTime {
    public static void main(String[] args) {
        int departureHour = 22;
        int departureMinute = 45;
        int durationMinutes = 195;

        int totalMinutes = (departureHour * 60) + departureMinute + durationMinutes;
        int daysWrapped = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;
        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        String depHourText = departureHour < 10 ? "0" + departureHour : "" + departureHour;
        String depMinuteText = departureMinute < 10 ? "0" + departureMinute : "" + departureMinute;
        String arrHourText = arrivalHour < 10 ? "0" + arrivalHour : "" + arrivalHour;
        String arrMinuteText = arrivalMinute < 10 ? "0" + arrivalMinute : "" + arrivalMinute;

        System.out.println("Departure: " + depHourText + ":" + depMinuteText);
        System.out.println("Duration: " + durationMinutes + " minutes");
        if (daysWrapped > 0) {
            System.out.println("Arrival: " + arrHourText + ":" + arrMinuteText + " (+" + daysWrapped + " day)");
        } else {
            System.out.println("Arrival: " + arrHourText + ":" + arrMinuteText);
        }
    }
}
