import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the number of array elements: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid size.");
                return;
            }
            int size = scanner.nextInt();

            if (size < 0) {
                System.out.println("Array size cannot be negative.");
                return;
            }

            int[] numbers = new int[size];

            for (int i = 0; i < size; i++) {
                System.out.print("Enter element " + (i + 1) + ": ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid integer.");
                    return;
                }
                numbers[i] = scanner.nextInt();
            }

            long sum = 0;
            for (int i = 0; i < numbers.length; i++) {
                sum += numbers[i];
            }

            System.out.println("Sum of array elements: " + sum);
        }
    }
}
