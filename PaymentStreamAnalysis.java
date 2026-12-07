
import java.util.*;
import java.util.stream.Collectors;

class Payment {

    String mode;
    double amount;
    String errorType;

    Payment(String mode, double amount, String errorType) {
        this.mode = mode;
        this.amount = amount;
        this.errorType = errorType;
    }
}

public class PaymentStreamAnalysis {

    public static void main(String[] args) {

        List<Payment> payments = Arrays.asList(

            new Payment("UPI", 2000, "None"),
            new Payment("Card", 3000, "None"),
            new Payment("UPI", 1500, "InvalidAmount"),
            new Payment("NetBanking", 4000, "None"),
            new Payment("Card", 2500, "NetworkError"),
            new Payment("UPI", 1000, "NetworkError"),
            new Payment("NetBanking", 3500, "None")
        );

        // Count failures by error type
        Map<String, Long> failures = payments.stream()

            .filter(p -> !p.errorType.equals("None"))

            .collect(Collectors.groupingBy(
                p -> p.errorType,
                Collectors.counting()
            ));

        System.out.println("Failures by Error Type:");

        failures.forEach((error, count) ->
            System.out.println(error + " = " + count)
        );

        // Total amount by payment mode
        Map<String, Double> totals = payments.stream()

            .filter(p -> p.errorType.equals("None"))

            .collect(Collectors.groupingBy(
                p -> p.mode,
                Collectors.summingDouble(p -> p.amount)
            ));

        System.out.println("\nTotal Amount by Payment Mode:");

        totals.forEach((mode, amount) ->
            System.out.println(mode + " = " + amount)
        );
    }
}
