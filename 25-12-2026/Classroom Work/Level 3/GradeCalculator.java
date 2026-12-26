import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Physics marks (0-100):");
        double physicsMarks = scanner.nextDouble();

        System.out.println("Enter Chemistry marks (0-100):");
        double chemistryMarks = scanner.nextDouble();

        System.out.println("Enter Mathematics marks (0-100):");
        double mathematicsMarks = scanner.nextDouble();

        if (physicsMarks < 0 || physicsMarks > 100
                || chemistryMarks < 0 || chemistryMarks > 100
                || mathematicsMarks < 0 || mathematicsMarks > 100) {
            System.out.println("Invalid marks. Please enter values between 0 and 100.");
        } else {
            double percentage = (physicsMarks + chemistryMarks + mathematicsMarks) / 3.0;
            String grade;
            String remarks;

            if (percentage >= 80) {
                grade = "A";
                remarks = "Level 4, above agency-normalized standards";
            } else if (percentage >= 70) {
                grade = "B";
                remarks = "Level 3, at agency-normalized standards";
            } else if (percentage >= 60) {
                grade = "C";
                remarks = "Level 2, below but approaching agency-normalized standards";
            } else if (percentage >= 50) {
                grade = "D";
                remarks = "Level 1, well below agency-normalized standards";
            } else if (percentage >= 40) {
                grade = "E";
                remarks = "Level 1-, too below agency-normalized standards";
            } else {
                grade = "R";
                remarks = "Remedial standards";
            }

            System.out.println("Average Percentage: " + percentage + "%");
            System.out.println("Grade: " + grade);
            System.out.println("Remarks: " + remarks);
        }

        scanner.close();
    }
}
