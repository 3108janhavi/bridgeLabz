
public class TemperatureSpike {
    public static void main(String[] args) {

        int[] readings = {4, -15, 6, 9, 7, 11};

        boolean found = false;

        for (int i = 0; i < readings.length; i++) {
            if (readings[i] < -10) {
                System.out.println("Skipped Glitch : " + readings[i] + " C");
                continue;
            }
            if (readings[i] > 8) {
                System.out.println("Danger Spike Halted at Reading #"
                        + (i + 1) + " (" + readings[i] + " C)");

                found = true;
                break;
            }
        }
        if (found == false) {
            System.out.println("All Safe");
        }
    }
}
