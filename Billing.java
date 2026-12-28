class Billing {

    // 1. No return type and with parameters
    static void subtotal(double price, int quantity) {
        double sub = price * quantity;
        System.out.println("Subtotal = " + sub);
    }

    // 2. Return subtotal to main function
    static double getSubtotal(double price, int quantity) {
        return price * quantity;
    }

    // 3. Return 12% GST amount
    static double getTax(double price, int quantity) {
        double sub = price * quantity;
        return sub * 12 / 100;
    }

    public static void main(String[] args) {

        double price = 100.0;
        int quantity = 5;

        subtotal(price, quantity);

        double sub = getSubtotal(price, quantity);
        System.out.println("Returned Subtotal = " + sub);

        double tax = getTax(price, quantity);
        System.out.println("GST (12%) = " + tax);
    }
}