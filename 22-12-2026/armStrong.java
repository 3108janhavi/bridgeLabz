
import java.util.Scanner;

public class armStrong {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numbers = {153, 240, 370};
        for (int num : numbers) {

            int original = num;
            int sum = 0;

            while (num > 0) {
                int digit = num % 10;
                sum = sum + (digit * digit * digit);
                num = num / 10;
            }

            if (sum == original) {
                System.out.println(original + " -> Special Match");
            } else {
                System.out.println(original + " -> Regular");
            }
        }

        sc.close();
    }
}
