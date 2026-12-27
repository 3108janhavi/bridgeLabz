import java.util.Scanner;

public class YoungestAndTallestFriend {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        for (int i = 0; i < names.length; i++) {
            System.out.println("Enter age of " + names[i] + ":");
            int age = scanner.nextInt();

            System.out.println("Enter height of " + names[i] + ":");
            double height = scanner.nextDouble();

            if (age <= 0 || height <= 0) {
                System.out.println("Age and height must be positive. Please re-enter.");
                i--;
                continue;
            }

            ages[i] = age;
            heights[i] = height;
        }

        int minAge = ages[0];
        double maxHeight = heights[0];

        for (int i = 1; i < names.length; i++) {
            if (ages[i] < minAge) {
                minAge = ages[i];
            }
            if (heights[i] > maxHeight) {
                maxHeight = heights[i];
            }
        }

        System.out.print("Youngest friend(s) (Age " + minAge + "): ");
        boolean firstYoungest = true;
        for (int i = 0; i < names.length; i++) {
            if (ages[i] == minAge) {
                if (!firstYoungest) {
                    System.out.print(", ");
                }
                System.out.print(names[i]);
                firstYoungest = false;
            }
        }
        System.out.println();

        System.out.print("Tallest friend(s) (Height " + maxHeight + "): ");
        boolean firstTallest = true;
        for (int i = 0; i < names.length; i++) {
            if (heights[i] == maxHeight) {
                if (!firstTallest) {
                    System.out.print(", ");
                }
                System.out.print(names[i]);
                firstTallest = false;
            }
        }
        System.out.println();

        scanner.close();
    }
}
