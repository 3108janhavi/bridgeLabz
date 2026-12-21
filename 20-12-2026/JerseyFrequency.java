
public class JerseyFrequency {
    public static void main(String[] args) {

        int[] tags = {3, 1, 3, 2, 1, 3, 4};

        for (int i = 0; i < tags.length; i++) {

            boolean alreadyPrinted = false;
            for (int j = 0; j < i; j++) {
                if (tags[i] == tags[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }
            if (alreadyPrinted) {
                continue;
            }
            int count = 0;
            for (int j = 0; j < tags.length; j++) {
                if (tags[i] == tags[j]) {
                    count++;
                }
            }

            System.out.println(tags[i] + " -> " + count + " player(s)");
        }
    }
}
