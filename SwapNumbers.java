import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter first integer: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid integer.");
                return;
            }
            int first = scanner.nextInt();

            System.out.print("Enter second integer: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid integer.");
                return;
            }
            int second = scanner.nextInt();

            System.out.println("Before swap: first = " + first + ", second = " + second);

            // XOR swaps the values using only the two existing variables.
            first = first ^ second;
            second = first ^ second;
            first = first ^ second;

            System.out.println("After swap: first = " + first + ", second = " + second);
        }
    }
}
