package product;

import java.util.ArrayList;

/**
 * Manages inventory for the store.
 *
 * Stores, searches, updates, and displays products.
 *
 * @author Ricardo Ramirez
 */
public class inventortmanager {
    private ArrayList<salableproduct> products;

    /**
     * Default constructor.
     */
    public inventortmanager() {
        products = new ArrayList<>();
    }

    /**
     * Adds a product to inventory.
     *
     * @param product the product to add
     */
    public void addProduct(salableproduct product) {
        products.add(product);
    }

    /**
     * Removes a product from inventory by name.
     *
     * @param productName the name of the product
     * @return true if removed, false otherwise
     */
    public boolean removeProduct(String productName) {
        salableproduct product = findProduct(productName);
        if (product != null) {
            products.remove(product);
            return true;
        }
        return false;
    }

    /**
     * Finds a product by name.
     *
     * @param productName the name of the product
     * @return the matching product, or null if not found
     */
    public salableproduct findProduct(String productName) {
        for (salableproduct product : products) {
            if (product.getName().equalsIgnoreCase(productName)) {
                return product;
            }
        }
        return null;
    }

    /**
     * Checks whether a product is in stock.
     *
     * @param productName the product name
     * @param amount the requested amount
     * @return true if available, false otherwise
     */
    public boolean isInStock(String productName, int amount) {
        salableproduct product = findProduct(productName);
        return product != null && product.getQuantity() >= amount;
    }

    /**
     * Reduces inventory stock for a product.
     *
     * @param productName the product name
     * @param amount the amount to reduce
     * @return true if successful, false otherwise
     */
    public boolean reduceStock(String productName, int amount) {
        salableproduct product = findProduct(productName);
        if (product != null) {
            return product.decreaseQuantity(amount);
        }
        return false;
    }

    /**
     * Restores stock for a product.
     *
     * @param productName the product name
     * @param amount the amount to restore
     */
    public void restoreStock(String productName, int amount) {
        salableproduct product = findProduct(productName);
        if (product != null) {
            product.increaseQuantity(amount);
        }
    }

    /**
     * Displays all products in inventory.
     */
    public void displayInventory() {
        System.out.println("\n--- Inventory ---");
        for (salableproduct product : products) {
            System.out.println(product);
        }
    }

    /**
     * Gets the product list.
     *
     * @return list of products
     */
    public ArrayList<salableproduct> getProducts() {
        return products;
    }
}