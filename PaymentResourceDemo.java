
import java.io.*;

// Custom class implementing AutoCloseable
class AuditWriter implements AutoCloseable {

    public void writeAudit(String message) {
        System.out.println("Audit: " + message);
    }

    @Override
    public void close() {
        System.out.println("AuditWriter closed");
    }
}

// Custom BufferedReader to display closing message
class TrackingBufferedReader extends BufferedReader {

    TrackingBufferedReader(StringReader reader) {
        super(reader);
    }

    @Override
    public void close() throws IOException {
        System.out.println("BufferedReader closed");
        super.close();
    }
}

public class PaymentResourceDemo {

    public static void main(String[] args) {

        try (
            AuditWriter audit = new AuditWriter();

            TrackingBufferedReader br =
                new TrackingBufferedReader(
                    new StringReader("Payment 101\nPayment 102"))
        ) {

            String line;

            while ((line = br.readLine()) != null) {

                System.out.println("Reading: " + line);

                audit.writeAudit(line);
            }

        } catch (IOException e) {

            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Program completed");
    }
}
