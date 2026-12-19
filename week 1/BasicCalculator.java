import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Basic Calculator");
            System.out.print("Enter first number: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Please enter a valid number.");
                return;
            }
            double first = scanner.nextDouble();

            System.out.print("Enter an operator (+, -, *, /): ");
            if (!scanner.hasNext()) {
                System.out.println("Please enter an operator.");
                return;
            }
            String operator = scanner.next();

            System.out.print("Enter second number: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Please enter a valid number.");
                return;
            }
            double second = scanner.nextDouble();

            if (operator.equals("+")) {
                System.out.println("Result: " + (first + second));
            } else if (operator.equals("-")) {
                System.out.println("Result: " + (first - second));
            } else if (operator.equals("*")) {
                System.out.println("Result: " + (first * second));
            } else if (operator.equals("/")) {
                if (second == 0) {
                    System.out.println("Error: Cannot divide by zero.");
                } else {
                    System.out.println("Result: " + (first / second));
                }
            } else {
                System.out.println("Invalid operator.");
            }
        }
    }
}
