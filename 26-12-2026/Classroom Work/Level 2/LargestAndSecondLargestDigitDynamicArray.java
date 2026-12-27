import java.util.Scanner;

public class LargestAndSecondLargestDigitDynamicArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number:");
        long number = scanner.nextLong();

        if (number < 0) {
            number = -number;
        }

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        if (number == 0) {
            digits[index] = 0;
            index++;
        } else {
            while (number != 0) {
                if (index == maxDigit) {
                    maxDigit = maxDigit + 10;
                    int[] temp = new int[maxDigit];
                    for (int i = 0; i < digits.length; i++) {
                        temp[i] = digits[i];
                    }
                    digits = temp;
                }
                digits[index] = (int) (number % 10);
                number = number / 10;
                index++;
            }
        }

        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Total digits processed: " + index);
        System.out.println("Final array capacity: " + digits.length);
        System.out.println("Largest digit: " + largest);
        if (secondLargest == -1) {
            System.out.println("Second largest digit: None (all digits are identical)");
        } else {
            System.out.println("Second largest digit: " + secondLargest);
        }

        scanner.close();
    }
}
