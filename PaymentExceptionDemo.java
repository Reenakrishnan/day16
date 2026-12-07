
public class PaymentExceptionDemo {

    // Parent exception
    static class PaymentException extends Exception {
        PaymentException(String message) {
            super(message);
        }
    }

    // Child exception 1
    static class ValidationException extends PaymentException {
        ValidationException(String message) {
            super(message);
        }
    }

    // Child exception 2
    static class ReconciliationException extends PaymentException {
        ReconciliationException(String message) {
            super(message);
        }
    }

    static void validatePayment() throws PaymentException {

        int amount = -500;

        if (amount <= 0) {
            throw new ValidationException(
                "Payment amount is invalid");
        }
    }

    public static void main(String[] args) {

        try {
            validatePayment();
        }

        // Child exceptions first
        catch (ValidationException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }

        catch (ReconciliationException e) {
            System.out.println("Reconciliation Error: " + e.getMessage());
        }

        // Parent exception last
        catch (PaymentException e) {
            System.out.println("Payment Error: " + e.getMessage());
        }
    }
}
