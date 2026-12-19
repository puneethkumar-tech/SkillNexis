import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            if (!scanner.hasNextLine()) {
                System.out.println("Please enter a string.");
                return;
            }
            String original = scanner.nextLine();

            String reversed = new StringBuilder(original).reverse().toString();
            System.out.println("Reversed string: " + reversed);
        }
    }
}
