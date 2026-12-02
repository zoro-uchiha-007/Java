class Billing {
    static long toPaise(String rupees) {
        int dot = rupees.indexOf('.');
        if (dot < 0) {
            return Long.parseLong(rupees) * 100;
        }
        String whole = rupees.substring(0, dot);
        String frac = (rupees.substring(dot + 1) + "00").substring(0, 2);
        return Long.parseLong(whole) * 100 + Long.parseLong(frac);
    }

    static long applyDiscount(long paise, int percent) {
        return paise - (paise * percent * 2 + 100) / 200;
    }

    static long addGst(long paise, int rate) {
        return paise + (paise * rate * 2 + 100) / 200;
    }

    static String format(long paise) {
        return String.format("Rs. %d.%02d", paise / 100, paise % 100);
    }
}

public class Q2 {
    public static void main(String[] args) {
        System.out.println("double 0.1 + 0.2 = " + (0.1 + 0.2));
        long sum = Billing.toPaise("0.1") + Billing.toPaise("0.2");
        System.out.println("paise 0.1 + 0.2 = " + Billing.format(sum));
        System.out.println("Equals 0.3 exactly: " + (sum == Billing.toPaise("0.3")));

        long total = Billing.toPaise("199.99") + Billing.toPaise("49.50") + Billing.toPaise("1250.75");
        System.out.println("Subtotal: " + Billing.format(total));
        long discounted = Billing.applyDiscount(total, 12);
        System.out.println("After 12% discount: " + Billing.format(discounted));
        long finalBill = Billing.addGst(discounted, 18);
        System.out.println("After 18% GST: " + Billing.format(finalBill));
    }
}
