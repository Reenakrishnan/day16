
import java.io.*;
import java.util.*;

class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

public class PaymentFileReader {

    public static void main(String[] args) {

        String fileName = "payments.csv";

        // Create a sample CSV containing 200 records
        try (PrintWriter writer = new PrintWriter(fileName)) {

            writer.println("PaymentID,Amount");

            for (int i = 1; i <= 200; i++) {

                if (i == 5) {
                    writer.println(i + ",abc");
                }
                else if (i == 10) {
                    writer.println(i + ",-500");
                }
                else {
                    writer.println(i + "," + (i * 100));
                }
            }

        } catch (IOException e) {
            System.out.println("File creation error: " + e.getMessage());
            return;
        }

        int validCount = 0;
        int invalidCount = 0;

        // Read the CSV file
        try (BufferedReader br =
                new BufferedReader(new FileReader(fileName))) {

            String line;
            br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                try {
                    int id = Integer.parseInt(data[0]);
                    double amount = Double.parseDouble(data[1]);

                    if (amount <= 0) {
                        throw new InvalidAmountException(
                            "Amount must be positive");
                    }

                    System.out.println(
                        "Valid Payment: " + id + " Amount: " + amount);

                    validCount++;

                } catch (NumberFormatException e) {

                    System.out.println(
                        "Invalid number format: " + line);

                    invalidCount++;

                } catch (InvalidAmountException e) {

                    System.out.println(
                        "Invalid amount: " + line + " - " + e.getMessage());

                    invalidCount++;
                }
            }

        } catch (IOException e) {
            System.out.println("File reading error: " + e.getMessage());
        }

        System.out.println("\nTotal Valid Records: " + validCount);
        System.out.println("Total Invalid Records: " + invalidCount);
    }
}
