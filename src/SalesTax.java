public class SalesTax {
    public static void main(String[] args) {
        double price = 100.0;
        double taxRate = 0.05;
        double tax = price  * taxRate;
        double totalPrice = price + tax;

        System.out.println("Total Price (including tax): $" + totalPrice);
        System.out.println("The Tax on " + price + " is $" + tax);
    }
}
