import java.util.Scanner;

public class StudentGradeCalculator2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueCalculation = true;

        System.out.println("=== STUDENT GRADE CALCULATOR ===");

        while (continueCalculation) {
            // Get the number of subjects
            System.out.print("\nEnter the number of subjects: ");
            int numSubjects = scanner.nextInt();

            // Validate number of subjects
            while (numSubjects <= 0) {
                System.out.println("Number of subjects must be at least 1!");
                System.out.print("Enter the number of subjects: ");
                numSubjects = scanner.nextInt();
            }

            // Array to store marks
            double[] marks = new double[numSubjects];
            double totalMarks = 0;
            double maxPossibleMarks = numSubjects * 100;

            // Input marks for each subject
            System.out.println("\nEnter marks obtained (out of 100) for each subject:");
            for (int i = 0; i < numSubjects; i++) {
                System.out.print("Subject " + (i + 1) + ": ");
                marks[i] = scanner.nextDouble();

                // Validate marks (should be between 0 and 100)
                while (marks[i] < 0 || marks[i] > 100) {
                    System.out.println("Marks must be between 0 and 100!");
                    System.out.print("Subject " + (i + 1) + ": ");
                    marks[i] = scanner.nextDouble();
                }

                totalMarks += marks[i];
            }

            // Calculate average percentage
            double averagePercentage = (totalMarks / maxPossibleMarks) * 100;

            // Determine grade
            String grade;
            if (averagePercentage >= 90) {
                grade = "A+";
            } else if (averagePercentage >= 80) {
                grade = "A";
            } else if (averagePercentage >= 70) {
                grade = "B";
            } else if (averagePercentage >= 60) {
                grade = "C";
            } else if (averagePercentage >= 50) {
                grade = "D";
            } else if (averagePercentage >= 44) {
                grade = "P";
            } else {
                grade = "F";
            }

            // Display results
            System.out.println("\n=== RESULTS ===");
            System.out.println("Total Marks: " + totalMarks + "/" + maxPossibleMarks);
            System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
            System.out.println("Grade: " + grade);

            // Display subject-wise marks
            System.out.println("\nSubject-wise Marks:");
            for (int i = 0; i < numSubjects; i++) {
                System.out.printf("Subject %d: %.2f/100\n", (i + 1), marks[i]);
            }

            // Ask if user wants to calculate for another student
            System.out.print("\nDo you want to calculate grades for another student? (yes/no): ");
            String response = scanner.next();

            if (!response.equalsIgnoreCase("yes") && !response.equalsIgnoreCase("y")) {
                continueCalculation = false;
                System.out.println("\nThank you for using the Student Grade Calculator!");
            }
        }

        scanner.close();
    }
}