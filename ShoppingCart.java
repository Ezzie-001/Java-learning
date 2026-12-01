
import java.util.ArrayList;

public class ShoppingCart {
    public static void main(String[] args) {
        String[] products = {
            "Laptop", "Mouse", "Keyboard",
            "Monitor", "Headphones", "USB Cable"
        };

        int[] prices = {
            350000, 15000, 25000, 120000, 35000, 5000
        };

        ArrayList<String> cart = new ArrayList<>();

        cart.add("Laptop");
        cart.add("Mouse");
        cart.add("Keyboard");

        String search = "  laptop  ";
        search = search.trim().toLowerCase();
        boolean productFound = false;

        for (int i = 0; i < products.length; i++) {
            if (products[i].toLowerCase().equals(search)) {
                productFound = true;
                break;
            }
        }

        if (productFound) {
            System.out.println("Product exists!");
        } else {
            System.out.println("Product not found!");
        }

        cart.add("Monitor");

        cart.remove(cart.size() - 1);

        System.out.println("\n========== SHOPPING RECEIPT ==========");
        System.out.println("\nCustomer Cart:");

        String receipt = "";

        for (int i = 0; i < cart.size(); i++) {

            for (int j = 0; j < products.length; j++) {

                if (cart.get(i).equals(products[j])) {

                    receipt += (i + 1) + ". " +
                        cart.get(i) + " - ₦" +
                        String.format("%,d", prices[j]) + "\n";
                }
            }
        }

        System.out.println(receipt);

        int subtotal = 0;
        for (int i = 0; i < cart.size(); i++) {
            for (int j = 0; j < products.length; j++) {
                if (cart.get(i).equals(products[j])) {
                    subtotal += prices[j];
                    break;
                }
            }
        }

        int discount = 0;

        if (subtotal >= 50000) {
            discount = 15;
        } else if (subtotal >= 25000) {
            discount = 10;
        }

        int discountAmount = subtotal * discount / 100;

        int finalAmount = subtotal - discountAmount;

        System.out.println("Products above ₦30,000:");

        for (int i = 0; i < products.length; i++) {

            if (prices[i] > 30000) {
                System.out.println(products[i]);
            }
        }

        System.out.println("Subtotal: ₦" +
            String.format("%,d", subtotal));

        System.out.println("Discount: " + discount + "%");

        System.out.println("Discount Amount: ₦" +
            String.format("%,d", discountAmount));

        System.out.println("\nFinal Amount: ₦" +
            String.format("%,d", finalAmount));

        System.out.println("======================================");
    }
}
