package product;

import java.util.ArrayList;

/**
 * Represents a shopping cart for the store items.
 *
 * Holds products selected by the user for purchase.
 *
 * @author Ricardo Ramirez
 */
public class ShoppingCart {
    private ArrayList<salableproduct> cartItems;

    /**
     * Default constructor.
     */
    public ShoppingCart() {
        cartItems = new ArrayList<>();
    }

    /**
     * Adds a product and quantity to the cart.
     *
     * @param product the original product
     * @param amount the quantity to add
     */
    public void addToCart(salableproduct product, int amount) {
        salableproduct cartProduct = new salableproduct(
        );
        cartItems.add(cartProduct);
    }

    /**
     * Removes a product from the cart by name.
     *
     * @param productName the product name
     * @return true if removed, false otherwise
     */
    public boolean removeFromCart(String productName) {
        for (int i = 0; i < cartItems.size(); i++) {
            if (cartItems.get(i).getName().equalsIgnoreCase(productName)) {
                cartItems.remove(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Clears the cart.
     */
    public void clearCart() {
        cartItems.clear();
    }

    /**
     * Calculates the total cart cost.
     *
     * @return total cart price
     */
    public double getTotal() {
        double total = 0.0;
        for (salableproduct product : cartItems) {
            total += product.getPrice() * product.getQuantity();
        }
        return total;
    }

    /**
     * Displays the cart contents.
     * @param <cartItems>
     */
    public <cartItems> void displayCart() {
        System.out.println("\n--- Shopping Cart ---");
        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty.");
        } else {
            for (salableproduct product : cartItems) {
                System.out.println(product);
            }
            System.out.println("Cart Total: $" + String.format("%.2f", getTotal()));
        }
    }

    /**
     * Gets the cart item list.
     *
     * @return list of cart items
     */
    public ArrayList<salableproduct> getCartItems() {
        return cartItems;
    }
}
