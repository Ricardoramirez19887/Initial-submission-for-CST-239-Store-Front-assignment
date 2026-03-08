package product;

/**
 * Represents the store front interface that coordinates
 * inventory and shopping cart operations.
 *
 * Supports initializing the store, purchasing products,
 * and canceling purchases.
 *
 * @author Ricardo Ramirez
 */
public class StoreFront {
    private inventortmanager inventoryManager;
    private ShoppingCart shoppingCart;

    /**
     * Default constructor.
     */
    public StoreFront() {
        inventoryManager = new inventortmanager();
        shoppingCart = new ShoppingCart();
    }

    /**
     * Initializes the store with sample products.
     */
    public void initializeStore() {
        inventoryManager.addProduct(new salableproduct());
        inventoryManager.addProduct(new salableproduct());
        inventoryManager.addProduct(new salableproduct());
        inventoryManager.addProduct(new salableproduct());
    }

    /**
     * Purchases a product if inventory is available.
     *
     * @param productName the product name
     * @param amount the purchase amount
     * @return true if successful, false otherwise
     */
    public boolean purchaseProduct(String productName, int amount) {
        if (inventoryManager.isInStock(productName, amount)) {
            salableproduct product = inventoryManager.findProduct(productName);
            inventoryManager.reduceStock(productName, amount);
            shoppingCart.addToCart(product, amount);
            System.out.println(amount + " " + productName + "(s) added to cart.");
            return true;
        } else {
            System.out.println("Purchase failed. Product unavailable or insufficient stock.");
            return false;
        }
    }

    /**
     * Cancels a purchase by removing a product from the cart
     * and restoring it to inventory.
     *
     * @param productName the product name
     * @return true if canceled successfully, false otherwise
     */
    public boolean cancelPurchase(String productName) {
        for (salableproduct product : shoppingCart.getCartItems()) {
            if (product.getName().equalsIgnoreCase(productName)) {
                int quantity = product.getQuantity();
                if (shoppingCart.removeFromCart(productName)) {
                    inventoryManager.restoreStock(productName, quantity);
                    System.out.println("Purchase canceled for " + productName + ".");
                    return true;
                }
            }
        }
        System.out.println("Cancel failed. Product not found in cart.");
        return false;
    }

    /**
     * Displays the available store products.
     */
    public void showProducts() {
        inventoryManager.displayInventory();
    }

    /**
     * Displays the shopping cart.
     */
    public void showCart() {
        shoppingCart.displayCart();
    }

    /**
     * Gets the inventory manager.
     *
     * @return inventory manager
     */
    public inventortmanager getInventoryManager() {
        return inventoryManager;
    }

    /**
     * Gets the shopping cart.
     *
     * @return shopping cart
     */
    public ShoppingCart getShoppingCart() {
        return shoppingCart;
    }
}