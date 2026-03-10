import java.math.BigDecimal;
import java.math.RoundingMode;

public class taxcalculator {
    public static void main(String[] args) {
        // Using double (incorrect way)
        double netPriceDouble = 9.99;
        double vatRateDouble = 0.23;

        System.out.println("=== CALCULATIONS USING DOUBLE (WITH PRECISION ISSUES) ===");
        System.out.println("Net price (double): " + netPriceDouble);

        double grossPriceDouble = netPriceDouble * (1 + vatRateDouble);
        System.out.println("Gross price (double): " + grossPriceDouble);

        double totalGrossDouble = grossPriceDouble * 10000;
        System.out.println("Total gross for 10000 items (double): " + totalGrossDouble);

        double totalNetDouble = totalGrossDouble / (1 + vatRateDouble);
        System.out.println("Total net for 10000 items (double - calculated from gross): " + totalNetDouble);
        System.out.println("Expected net for 10000 items: " + (netPriceDouble * 10000));
        System.out.println("Difference: " + ((netPriceDouble * 10000) - totalNetDouble));

        System.out.println("\n=== CALCULATIONS USING BIGDECIMAL (CORRECT WAY) ===");

        // Using BigDecimal (correct way)
        BigDecimal netPriceBD = new BigDecimal("9.99");
        BigDecimal vatRateBD = new BigDecimal("0.23");
        BigDecimal oneHundred = new BigDecimal("100");
        BigDecimal quantity = new BigDecimal("10000");

        System.out.println("Net price (BigDecimal): " + netPriceBD);

        // Calculate gross price: net * (1 + vat)
        BigDecimal grossPriceBD = netPriceBD.multiply(BigDecimal.ONE.add(vatRateBD));
        System.out.println("Gross price (BigDecimal): " + grossPriceBD);

        // Calculate total gross for 10000 items
        BigDecimal totalGrossBD = grossPriceBD.multiply(quantity);
        System.out.println("Total gross for 10000 items (BigDecimal): " + totalGrossBD);

        // Calculate total net from gross (should equal netPriceBD * 10000)
        BigDecimal totalNetFromGrossBD = totalGrossBD.divide(BigDecimal.ONE.add(vatRateBD), 10, RoundingMode.HALF_UP);
        System.out.println("Total net for 10000 items (BigDecimal - calculated from gross): " + totalNetFromGrossBD);

        // Expected net
        BigDecimal expectedTotalNetBD = netPriceBD.multiply(quantity);
        System.out.println("Expected total net for 10000 items: " + expectedTotalNetBD);

        // Compare
        System.out.println("\n=== COMPARISON ===");
        System.out.println("Double calculation error: " +
                (expectedTotalNetBD.subtract(new BigDecimal(totalNetDouble)).abs()));
        System.out.println("BigDecimal calculation error: " +
                (expectedTotalNetBD.subtract(totalNetFromGrossBD).abs()));

        System.out.println("\n=== CONCLUSIONS ===");
        System.out.println("1. Double calculations can introduce rounding errors due to binary representation of decimal numbers");
        System.out.println("2. BigDecimal should be used for financial calculations where precision is critical");
        System.out.println("3. The error in double calculations increases with the number of operations");
        System.out.println("4. BigDecimal provides exact decimal arithmetic but is slower than double");
    }
}
