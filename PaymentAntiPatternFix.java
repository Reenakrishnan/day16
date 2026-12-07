
import java.io.*;

public class PaymentAntiPatternFix {

    public static void processPayment(String amount)
            throws IOException {

        try (BufferedReader br = new BufferedReader(
                new StringReader(amount))) {

            String value = br.readLine();

            double payment = Double.parseDouble(value);

            if (payment <= 0) {
                throw new IllegalArgumentException(
                    "Amount must be positive");
            }

            System.out.println(
                "Payment processed: " + payment);
        }
    }

    public static void main(String[] args) {

        try {
            processPayment("5000");
        }

        catch (NumberFormatException e) {
            System.out.println(
                "Invalid numeric value: " + e.getMessage());
        }

        catch (IllegalArgumentException e) {
            System.out.println(
                "Payment validation failed: " + e.getMessage());
        }

        catch (IOException e) {
            System.out.println(
                "File reading error: " + e.getMessage());
        }
    }
}
