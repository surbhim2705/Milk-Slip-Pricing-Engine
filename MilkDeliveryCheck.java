import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;

public class MilkDeliveryCheck {
    public static void main(String[] args) {
        Path csvPath = args.length > 0
                ? Path.of(args[0])
                : Path.of("starter", "data", "golden_cases.csv");

        BigDecimal total = BigDecimal.ZERO;
        int acceptedCount = 0;

        System.out.println("ACCEPTED DELIVERIES");
        System.out.printf("%-5s %-10s %-12s %-12s %-8s%n",
                "Case", "Litres", "Calculated", "Expected", "Result");

        System.out.println("------------------------------------------------------");

        try (BufferedReader reader = Files.newBufferedReader(csvPath)) {
            String line = reader.readLine(); // Skip the header row.

            while ((line = reader.readLine()) != null) {
                // The supplied golden_cases.csv has no commas inside its fields.
                String[] columns = line.split(",", -1);
                if (columns.length < 11) {
                    continue;
                }

                String caseId = columns[0].trim();
                String status = columns[7].trim();
                String why = columns[10].trim();

                if ("ACCEPTED".equals(status)) {
                    BigDecimal litres = new BigDecimal(columns[3].trim())
                            .setScale(1, RoundingMode.HALF_UP);
                    BigDecimal rate = new BigDecimal(columns[8].trim());
                    BigDecimal expectedAmount = new BigDecimal(columns[9].trim())
                            .setScale(2, RoundingMode.HALF_UP);

                    BigDecimal amount = litres.multiply(rate)
                            .setScale(2, RoundingMode.HALF_UP);

                    String result = amount.compareTo(expectedAmount) == 0
                            ? "OK" : "WRONG";

                    System.out.printf("%-5s %-10s %-12s %-12s %-8s%n",
                            caseId, litres.toPlainString(),
                            amount.toPlainString(),
                            expectedAmount.toPlainString(), result);

                    total = total.add(amount);
                    acceptedCount++;
                } else {
                    // Refused/capped rows are shown separately below.
                }
            }
        } catch (IOException | NumberFormatException ex) {
            System.err.println("Could not read or process CSV: " + ex.getMessage());
            return;
        }

        System.out.println();
        System.out.println("ROWS NOT ACCEPTED");
        try (BufferedReader reader = Files.newBufferedReader(csvPath)) {
            reader.readLine(); // Skip header.
            String line;

            while ((line = reader.readLine()) != null) {
                String[] columns = line.split(",", -1);
                if (columns.length < 11) {
                    continue;
                }

                String status = columns[7].trim();
                if (!"ACCEPTED".equals(status)) {
                    System.out.printf("%s | %s | %s%n",
                            columns[0].trim(), status, columns[10].trim());
                }
            }
        } catch (IOException ex) {
            System.err.println("Could not read refused rows: " + ex.getMessage());
            return;
        }

        System.out.println();
        System.out.println("Accepted rows: " + acceptedCount);
        System.out.println("Total amount: Rs. " + total.setScale(2, RoundingMode.HALF_UP));
        if (acceptedCount != 20) {
            System.out.println("WARNING: Expected 20 accepted rows.");
        }
    }
}
