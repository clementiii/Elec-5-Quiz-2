import java.util.ArrayList;
// Seller class demonstrating INHERITANCE and POLYMORPHISM
public class Seller extends User {
    private ArrayList<Product> productsListed;

    public Seller(String username, String userId, String email) {
        super(username, userId, email);
        this.productsListed = new ArrayList<>();
    }

    @Override
    public void viewDashboard() {
        System.out.println("=== SELLER DASHBOARD ===");
        System.out.println("Welcome, " + getUsername());
        System.out.println("Products Listed: " + productsListed.size());
    }

    public void addProduct(Product product) {
        productsListed.add(product);
        System.out.println("Product added: " + product.getName());
    }
    
    public ArrayList<Product> getProductsListed() {
        return productsListed;
    }
    
    public void removeProduct(Product product) {
        productsListed.remove(product);
    }

    public String getProductsList() {
        if (productsListed.isEmpty()) {
            return "No products listed yet.";
        }
        StringBuilder sb = new StringBuilder();
        for (Product p : productsListed) {
            sb.append(p.getProductInfo()).append("\n");
        }
        return sb.toString();
    }
}
