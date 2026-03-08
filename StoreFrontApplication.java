package product;

import java.util.Scanner;

/**
 * Main application class that exercises store functionality.
 *
 * Demonstrates initializing the store, purchasing products,
 * canceling purchases, and viewing inventory and cart details.
 *
 * @author Ricardo Ramirez
 */
public class StoreFrontApplication {

    /**
     * Main method to run the Store Front application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StoreFront store = new StoreFront();
        store.initializeStore();

        boolean running = true;

        while (running) {
            System.out.println("\n=== Store Front Menu ===");
            System.out.println("1. Show Products");
            System.out.println("2. Purchase Product");
            System.out.println("3. Cancel Purchase");
            System.out.println("4. Show Shopping Cart");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    store.showProducts();
                    break;
                case 2:
                    System.out.print("Enter product name: ");
                    String buyName = scanner.nextLine();
                    System.out.print("Enter quantity: ");
                    int buyQty = scanner.nextInt();
                    scanner.nextLine();
                    store.purchaseProduct(buyName, buyQty);
                    break;
                case 3:
                    System.out.print("Enter product name to cancel: ");
                    String cancelName = scanner.nextLine();
                    store.cancelPurchase(cancelName);
                    break;
                case 4:
                    store.showCart();
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting Store Front Application.");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }
}