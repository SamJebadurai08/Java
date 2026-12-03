
class Billing {

    // Convert rupees into paise
    long toPaise(String rupees) {
        String[] parts = rupees.split("\\.");

        long rupee = Long.parseLong(parts[0]);
        long paise = 0;

        if (parts.length > 1) {
            String decimal = parts[1];

            if (decimal.length() > 2) {
                throw new IllegalArgumentException(
                    "Maximum two decimal places allowed");
            }

            if (decimal.length() == 1) {
                decimal = decimal + "0";
            }

            paise = Long.parseLong(decimal);
        }

        return rupee * 100 + paise;
    }

    // Apply discount with nearest-paise rounding
    long applyDiscount(long paise, int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Invalid discount");
        }

        return (paise * (100 - percent) + 50) / 100;
    }

    // Add GST with nearest-paise rounding
    long addGst(long paise, int rate) {
        if (rate < 0) {
            throw new IllegalArgumentException("Invalid GST rate");
        }

        return (paise * (100 + rate) + 50) / 100;
    }

    // Convert paise into rupees format
    String format(long paise) {
        long rupees = paise / 100;
        long remainingPaise = paise % 100;

        return String.format("Rs. %d.%02d",
                rupees, remainingPaise);
    }
}

public class Main {
    public static void main(String[] args) {

        Billing b = new Billing();

        // Exact addition
        long a = b.toPaise("0.10");
        long c = b.toPaise("0.20");

        long sum = a + c;

        System.out.println("0.10 + 0.20 = " + b.format(sum));

        // Three items
        long item1 = b.toPaise("100.00");
        long item2 = b.toPaise("200.00");
        long item3 = b.toPaise("300.00");

        // Calculate subtotal
        long subtotal = item1 + item2 + item3;

        System.out.println("Subtotal: " + b.format(subtotal));

        // Apply 12% discount
        long discounted = b.applyDiscount(subtotal, 12);

        System.out.println("After 12% Discount: "
                + b.format(discounted));

        // Add 18% GST
        long finalBill = b.addGst(discounted, 18);

        System.out.println("Final Bill with 18% GST: "
                + b.format(finalBill));
    }
}
