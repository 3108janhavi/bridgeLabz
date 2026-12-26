public class PrimeFactorization {
    public static void main(String[] args) {
        int number = 360;
        int originalNumber = number;
        int divisor = 2;

        System.out.print("Prime Factors of " + originalNumber + ": [");

        boolean firstFactor = true;

        while (divisor <= number / divisor) {
            while (number % divisor == 0) {
                if (!firstFactor) {
                    System.out.print(", ");
                }

                System.out.print(divisor);
                firstFactor = false;
                number = number / divisor;
            }

            divisor++;
        }

        if (number > 1) {
            if (!firstFactor) {
                System.out.print(", ");
            }

            System.out.print(number);
        }

        System.out.println("]");
    }
}
