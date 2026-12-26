
public class LongestConsecutiveRun {
    public static void main(String[] args) {
        int[] numbers = {100, 4, 200, 1, 3, 2};

        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] > numbers[j]) {
                    int temp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = temp;
                }
            }
        }

        int currentCount = 1;
        int longestCount = 1;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] == numbers[i - 1]) {
                continue;
            }

            if (numbers[i] == numbers[i - 1] + 1) {
                currentCount++;
            } else {
                currentCount = 1;
            }

            if (currentCount > longestCount) {
                longestCount = currentCount;
            }
        }
        System.out.println("Longest Consecutive Run Length: " + longestCount);
    }
}
