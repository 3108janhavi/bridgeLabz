import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int employeeCount = 10;
        double[] salaries = new double[employeeCount];
        double[] yearsOfService = new double[employeeCount];
        double[] bonuses = new double[employeeCount];
        double[] newSalaries = new double[employeeCount];

        for (int i = 0; i < salaries.length; i++) {
            System.out.println("Enter salary for employee " + (i + 1) + ":");
            double salary = scanner.nextDouble();

            System.out.println("Enter years of service for employee " + (i + 1) + ":");
            double years = scanner.nextDouble();

            if (salary < 0 || years < 0) {
                System.out.println("Invalid input. Salary and years of service must be non-negative. Please re-enter.");
                i--;
                continue;
            }

            salaries[i] = salary;
            yearsOfService[i] = years;
        }

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        for (int i = 0; i < salaries.length; i++) {
            if (yearsOfService[i] > 5) {
                bonuses[i] = salaries[i] * 0.05;
            } else if (yearsOfService[i] < 5) {
                bonuses[i] = salaries[i] * 0.02;
            } else {
                System.out.println("Employee " + (i + 1) + " has exactly 5 years of service. Bonus rate is unspecified and set to 0 pending confirmation.");
                bonuses[i] = 0.0;
            }

            newSalaries[i] = salaries[i] + bonuses[i];
            totalBonus = totalBonus + bonuses[i];
            totalOldSalary = totalOldSalary + salaries[i];
            totalNewSalary = totalNewSalary + newSalaries[i];
        }

        System.out.println("Total old salary: " + totalOldSalary);
        System.out.println("Total bonus payout: " + totalBonus);
        System.out.println("Total new salary: " + totalNewSalary);

        scanner.close();
    }
}
