package product;

public class salableproduct {
	  private String name;
	    private String description;
	    private double price;
	    private int quantity;

	    /**
	     * Default constructor.
	     * @return 
	     */
	    public void SalableProduct() {
	        this.name = "";
	        this.description = "";
	        this.price = 0.0;
	        this.quantity = 0;
	    }

	    /**
	     * Constructs a SalableProduct with all fields.
	     *
	     * @param name the product name
	     * @param description the product description
	     * @param price the product price
	     * @param quantity the product quantity
	     * @return 
	     */
	    public void SalableProduct(String name, String description, double price, int quantity) {
	        this.name = name;
	        this.description = description;
	        this.price = price;
	        this.quantity = quantity;
	    }

	    /**
	     * Gets the product name.
	     *
	     * @return the product name
	     */
	    public String getName() {
	        return name;
	    }

	    /**
	     * Sets the product name.
	     *
	     * @param name the product name
	     */
	    public void setName(String name) {
	        this.name = name;
	    }

	    /**
	     * Gets the product description.
	     *
	     * @return the product description
	     */
	    public String getDescription() {
	        return description;
	    }

	    /**
	     * Sets the product description.
	     *
	     * @param description the product description
	     */
	    public void setDescription(String description) {
	        this.description = description;
	    }

	    /**
	     * Gets the product price.
	     *
	     * @return the product price
	     */
	    public double getPrice() {
	        return price;
	    }

	    /**
	     * Sets the product price.
	     *
	     * @param price the product price
	     */
	    public void setPrice(double price) {
	        this.price = price;
	    }

	    /**
	     * Gets the product quantity.
	     *
	     * @return the product quantity
	     */
	    public int getQuantity() {
	        return quantity;
	    }

	    /**
	     * Sets the product quantity.
	     *
	     * @param quantity the product quantity
	     */
	    public void setQuantity(int quantity) {
	        this.quantity = quantity;
	    }

	    /**
	     * Increases the quantity by the given amount.
	     *
	     * @param amount the amount to add
	     */
	    public void increaseQuantity(int amount) {
	        if (amount > 0) {
	            quantity += amount;
	        }
	    }

	    /**
	     * Decreases the quantity by the given amount.
	     *
	     * @param amount the amount to subtract
	     * @return true if successful, false otherwise
	     */
	    public boolean decreaseQuantity(int amount) {
	        if (amount > 0 && quantity >= amount) {
	            quantity -= amount;
	            return true;
	        }
	        return false;
	    }

	    /**
	     * Returns a string representation of the product.
	     *
	     * @return product details as a string
	     */
	    @Override
	    public String toString() {
	        return "Product: " + name +
	               " | Description: " + description +
	               " | Price: $" + String.format("%.2f", price) +
	               " | Quantity: " + quantity;
	    }
	}