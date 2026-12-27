import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of students:");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Number of students must be positive.");
            scanner.close();
            return;
        }

        double[] physicsMarks = new double[number];
        double[] chemistryMarks = new double[number];
        double[] mathMarks = new double[number];
        double[] percentages = new double[number];
        String[] grades = new String[number];

        for (int i = 0; i < number; i++) {
            System.out.println("Enter Physics marks (0-100) for student " + (i + 1) + ":");
            double physics = scanner.nextDouble();

            System.out.println("Enter Chemistry marks (0-100) for student " + (i + 1) + ":");
            double chemistry = scanner.nextDouble();

            System.out.println("Enter Mathematics marks (0-100) for student " + (i + 1) + ":");
            double math = scanner.nextDouble();

            if (physics < 0 || physics > 100 || chemistry < 0 || chemistry > 100 || math < 0 || math > 100) {
                System.out.println("Invalid marks. Please enter values between 0 and 100.");
                i--;
                continue;
            }

            physicsMarks[i] = physics;
            chemistryMarks[i] = chemistry;
            mathMarks[i] = math;
            percentages[i] = (physics + chemistry + math) / 3.0;

            if (percentages[i] >= 80) {
                grades[i] = "A";
            } else if (percentages[i] >= 70) {
                grades[i] = "B";
            } else if (percentages[i] >= 60) {
                grades[i] = "C";
            } else if (percentages[i] >= 50) {
                grades[i] = "D";
            } else if (percentages[i] >= 40) {
                grades[i] = "E";
            } else {
                grades[i] = "R";
            }
        }

        for (int i = 0; i < number; i++) {
            System.out.println("Student " + (i + 1)
                    + ": Physics = " + physicsMarks[i]
                    + ", Chemistry = " + chemistryMarks[i]
                    + ", Mathematics = " + mathMarks[i]
                    + ", Percentage = " + percentages[i] + "%"
                    + ", Grade = " + grades[i]);
        }

        scanner.close();
    }
}
