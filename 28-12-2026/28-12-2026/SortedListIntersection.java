public class SortedListIntersection {
    public static void main(String[] args) {
        int[] shelfA = {10, 20, 20, 30, 50};
        int[] shelfB = {20, 30, 30, 40, 50};

        int maxSize = shelfA.length < shelfB.length ? shelfA.length : shelfB.length;
        int[] common = new int[maxSize];
        int count = 0;

        int i = 0;
        int j = 0;

        while (i < shelfA.length && j < shelfB.length) {
            if (shelfA[i] < shelfB[j]) {
                i++;
            } else if (shelfA[i] > shelfB[j]) {
                j++;
            } else {
                if (count == 0 || common[count - 1] != shelfA[i]) {
                    common[count] = shelfA[i];
                    count++;
                }
                i++;
                j++;
            }
        }

        System.out.print("Output: [");
        for (int k = 0; k < count; k++) {
            System.out.print(common[k]);
            if (k < count - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
