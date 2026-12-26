import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double bonusPercentage = 5.0;
        double bonusRate = bonusPercentage / 100.0;
        int minimumServiceYears = 5;

        System.out.println("Enter employee salary:");
        double salary = scanner.nextDouble();

        System.out.println("Enter years of service:");
        int yearsOfService = scanner.nextInt();

        if (salary < 0 || yearsOfService < 0) {
            System.out.println("Salary and years of service cannot be negative.");
        } else if (yearsOfService > minimumServiceYears) {
            double bonusAmount = salary * bonusRate;
            System.out.println("The bonus amount is: " + bonusAmount);
        } else {
            double bonusAmount = 0.0;
            System.out.println("No bonus. The bonus amount is: " + bonusAmount);
        }

        scanner.close();
    }
}
