import java.util.ArrayList;
import java.util.HashMap;

// Buyer class demonstrating INHERITANCE, POLYMORPHISM, and INTERFACE implementation
public class Buyer extends User implements Purchasable {
    private HashMap<Product, Integer> cart; 
    private ArrayList<String> purchaseHistory;
    
    public Buyer(String username, String userId, String email) {
        super(username, userId, email); 
        this.cart = new HashMap<>();
        this.purchaseHistory = new ArrayList<>();
    }

    @Override
    public void viewDashboard() {
        System.out.println("=== BUYER DASHBOARD ===");
        System.out.println("Welcome, " + getUsername());
        System.out.println("Items in cart: " + cart.size());
    }

    @Override
    public void addToCart(Product product, int quantity) {
        if (quantity > 0 && quantity <= product.getQuantity()) {
            cart.put(product, quantity);
            System.out.println("Added " + quantity + " x " + product.getName() + " to cart");
        } else {
            System.out.println("Invalid quantity or insufficient stock!");
        }
    }

    @Override
    public boolean checkout() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return false;
        }
        
        boolean allSuccess = true;
        StringBuilder purchaseDetails = new StringBuilder("Purchase:\n");
        
        for (HashMap.Entry<Product, Integer> entry : cart.entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            
            if (product.reduceQuantity(quantity)) {
                purchaseDetails.append(quantity).append(" x ").append(product.getName()).append("\n");
            } else {
                System.out.println("Failed to purchase " + product.getName() + " - Out of stock!");
                allSuccess = false;
            }
        }
        
        if (allSuccess) {
            purchaseHistory.add(purchaseDetails.toString());
            cart.clear();
            System.out.println("Checkout successful!");
            return true;
        } else {
            System.out.println("Some items could not be purchased.");
            return false;
        }
    }

    @Override
    public void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        
        System.out.println("=== YOUR CART ===");
        double total = 0;
        for (HashMap.Entry<Product, Integer> entry : cart.entrySet()) {
            Product p = entry.getKey();
            int qty = entry.getValue();
            double subtotal = p.getPrice() * qty;
            total += subtotal;
            System.out.println(qty + " x " + p.getName() + " - $" + subtotal);
        }
        System.out.println("Total: $" + total);
    }
    
    public HashMap<Product, Integer> getCart() {
        return cart;
    }
    
    public void clearCart() {
        cart.clear();
    }
    
    public ArrayList<String> getPurchaseHistory() {
        return purchaseHistory;
    }
}
