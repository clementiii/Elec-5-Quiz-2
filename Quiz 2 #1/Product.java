// Product class demonstrating ENCAPSULATION
public class Product {
    private String productId;
    private String name;
    private double price;
    private int quantity;
    private String sellerName;

    public Product(String productId, String name, double price, int quantity, String sellerName) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.sellerName = sellerName;
    }

    public String getProductId() {
        return productId;
    }
    
    public String getName() {
        return name;
    }
    
    public double getPrice() {
        return price;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public String getSellerName() {
        return sellerName;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }
    
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }
    
    public void setQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        }
    }

    public boolean reduceQuantity(int amount) {
        if (amount <= quantity && amount > 0) {
            quantity -= amount;
            return true;
        }
        return false;
    }

    public String getProductInfo() {
        return name + " - $" + price + " (Stock: " + quantity + ") [Seller: " + sellerName + "]";
    }
    
    @Override
    public String toString() {
        return getProductInfo();
    }
}
