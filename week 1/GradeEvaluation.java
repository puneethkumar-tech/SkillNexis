import java.util.Scanner;

public class GradeEvaluation {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter marks (0-100): ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Please enter valid marks.");
                return;
            }
            double marks = scanner.nextDouble();

            if (Double.isNaN(marks) || marks < 0 || marks > 100) {
                System.out.println("Marks must be between 0 and 100.");
            } else if (marks >= 90) {
                System.out.println("Grade: A");
            } else if (marks >= 75) {
                System.out.println("Grade: B");
            } else if (marks >= 50) {
                System.out.println("Grade: C");
            } else {
                System.out.println("Grade: Fail");
            }
        }
    }
}
