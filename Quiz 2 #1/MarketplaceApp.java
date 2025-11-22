import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class MarketplaceApp extends JFrame {
    private ArrayList<Product> marketplace;
    private User currentUser;
    private ArrayList<Seller> registeredSellers;
    private ArrayList<Buyer> registeredBuyers;
    private Map<String, Seller> sellers;
    
    public MarketplaceApp() {
        marketplace = new ArrayList<>();
        registeredSellers = new ArrayList<>();
        registeredBuyers = new ArrayList<>();
        sellers = new HashMap<>();
        setupMainWindow();
    }
    
    private void setupMainWindow() {
        setTitle("Online Marketplace");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        showLoginScreen();
        setVisible(true);
    }
    
    private void showLoginScreen() {
        getContentPane().removeAll();
        setLayout(new BorderLayout());
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        
        JLabel title = new JLabel("Welcome to Marketplace", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        
        JLabel nameLabel = new JLabel("Enter your name:");
        JTextField nameField = new JTextField();
        
        JLabel emailLabel = new JLabel("Enter your email:");
        JTextField emailField = new JTextField();
        
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        JButton buyerBtn = new JButton("Login as Buyer");
        JButton sellerBtn = new JButton("Login as Seller");

        buyerBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            if (!name.isEmpty() && !email.isEmpty()) {
                Buyer buyer = findBuyer(name);
                if (buyer == null) {
                    buyer = new Buyer(name, "B" + System.currentTimeMillis(), email);
                    registeredBuyers.add(buyer);
                }
                currentUser = buyer;
                showBuyerDashboard(buyer);
            } else {
                JOptionPane.showMessageDialog(this, "Please enter name and email!");
            }
        });
        
        sellerBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            if (!name.isEmpty() && !email.isEmpty()) {
                Seller seller;
                if (sellers.containsKey(email)) {
                    seller = sellers.get(email);
                } else {
                    seller = findSeller(name);
                    if (seller == null) {
                        seller = new Seller(name, "S" + System.currentTimeMillis(), email);
                        registeredSellers.add(seller);
                    }
                    sellers.put(email, seller);
                }
                currentUser = seller;
                ensureMarketplaceHasSellerProducts(seller);
                showSellerDashboard(seller);
            } else {
                JOptionPane.showMessageDialog(this, "Please enter name and email!");
            }
        });
        
        buttonPanel.add(buyerBtn);
        buttonPanel.add(sellerBtn);

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(emailLabel);
        panel.add(emailField);
        panel.add(buttonPanel);

        add(panel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    private Seller findSeller(String name) {
        for (Seller s : registeredSellers) {
            if (s.getUsername().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    private Buyer findBuyer(String name) {
        for (Buyer b : registeredBuyers) {
            if (b.getUsername().equalsIgnoreCase(name)) {
                return b;
            }
        }
        return null;
    }

    private void ensureMarketplaceHasSellerProducts(Seller seller) {
        for (Product p : seller.getProductsListed()) {
            if (!marketplace.contains(p)) {
                marketplace.add(p);
            }
        }
    }
    
    private void showSellerDashboard(Seller seller) {
        getContentPane().removeAll();
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        JLabel userInfo = new JLabel(seller.getUserInfo()); // Using inherited method
        topPanel.add(userInfo);

        JPanel centerPanel = new JPanel(new BorderLayout());
        JLabel listLabel = new JLabel("Your Products:");
        DefaultListModel<Product> listModel = new DefaultListModel<>();
        JList<Product> productList = new JList<>(listModel);

        for (Product p : seller.getProductsListed()) {
            listModel.addElement(p);
        }
        
        JScrollPane scrollPane = new JScrollPane(productList);
        centerPanel.add(listLabel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(1, 3, 5, 5));
        JButton addProductBtn = new JButton("Add Product");
        JButton removeProductBtn = new JButton("Remove Product");
        JButton logoutBtn = new JButton("Logout");
        
        addProductBtn.addActionListener(e -> showAddProductDialog(seller, listModel));
        
        removeProductBtn.addActionListener(e -> {
            Product selected = productList.getSelectedValue();
            if (selected != null) {
                seller.removeProduct(selected);
                marketplace.remove(selected);
                listModel.removeElement(selected);
                JOptionPane.showMessageDialog(this, "Product removed!");
            } else {
                JOptionPane.showMessageDialog(this, "Select a product to remove!");
            }
        });
        
        logoutBtn.addActionListener(e -> showLoginScreen());
        
        bottomPanel.add(addProductBtn);
        bottomPanel.add(removeProductBtn);
        bottomPanel.add(logoutBtn);
        
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
        
        revalidate();
        repaint();
    }
    
    private void showAddProductDialog(Seller seller, DefaultListModel<Product> listModel) {
        JDialog dialog = new JDialog(this, "Add Product", true);
        dialog.setSize(350, 250);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        panel.add(new JLabel("Product Name:"));
        JTextField nameField = new JTextField();
        panel.add(nameField);
        
        panel.add(new JLabel("Price:"));
        JTextField priceField = new JTextField();
        panel.add(priceField);
        
        panel.add(new JLabel("Quantity:"));
        JTextField qtyField = new JTextField();
        panel.add(qtyField);
        
        JButton addBtn = new JButton("Add");
        JButton cancelBtn = new JButton("Cancel");
        
        addBtn.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                int qty = Integer.parseInt(qtyField.getText().trim());
                
                if (name.isEmpty() || price < 0 || qty < 0) {
                    JOptionPane.showMessageDialog(dialog, "Invalid input!");
                    return;
                }

                Product product = new Product(
                    "P" + System.currentTimeMillis(),
                    name,
                    price,
                    qty,
                    seller.getUsername()
                );
                
                seller.addProduct(product);
                marketplace.add(product);
                listModel.addElement(product);
                
                JOptionPane.showMessageDialog(dialog, "Product added successfully!");
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!");
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        panel.add(addBtn);
        panel.add(cancelBtn);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void showBuyerDashboard(Buyer buyer) {
        getContentPane().removeAll();
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        JLabel userInfo = new JLabel(buyer.getUserInfo());
        topPanel.add(userInfo);

        JPanel centerPanel = new JPanel(new BorderLayout());
        JLabel listLabel = new JLabel("Available Products:");
        DefaultListModel<Product> listModel = new DefaultListModel<>();
        JList<Product> productList = new JList<>(listModel);

        for (Product p : marketplace) {
            listModel.addElement(p);
        }
        
        JScrollPane scrollPane = new JScrollPane(productList);
        centerPanel.add(listLabel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        JButton addToCartBtn = new JButton("Add to Cart");
        JButton viewCartBtn = new JButton("View Cart");
        JButton checkoutBtn = new JButton("Checkout");
        JButton logoutBtn = new JButton("Logout");

        addToCartBtn.addActionListener(e -> {
            Product selected = productList.getSelectedValue();
            if (selected != null) {
                String qtyStr = JOptionPane.showInputDialog(this, "Enter quantity:");
                try {
                    int qty = Integer.parseInt(qtyStr);
                    buyer.addToCart(selected, qty); 
                    JOptionPane.showMessageDialog(this, "Added to cart!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid quantity!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Select a product first!");
            }
        });
        
        viewCartBtn.addActionListener(e -> showCartDialog(buyer));
        
        checkoutBtn.addActionListener(e -> {
            if (buyer.checkout()) { 
                JOptionPane.showMessageDialog(this, "Purchase successful!");
                listModel.clear();
                for (Product p : marketplace) {
                    listModel.addElement(p);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Checkout failed! Check cart.");
            }
        });
        
        logoutBtn.addActionListener(e -> showLoginScreen());
        
        bottomPanel.add(addToCartBtn);
        bottomPanel.add(viewCartBtn);
        bottomPanel.add(checkoutBtn);
        bottomPanel.add(logoutBtn);
        
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
        
        revalidate();
        repaint();
    }
    
    private void showCartDialog(Buyer buyer) {
        JDialog dialog = new JDialog(this, "Your Cart", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        
        JTextArea cartArea = new JTextArea();
        cartArea.setEditable(false);

        if (buyer.getCart().isEmpty()) {
            cartArea.setText("Your cart is empty.");
        } else {
            StringBuilder sb = new StringBuilder("=== YOUR CART ===\n\n");
            double total = 0;
            for (var entry : buyer.getCart().entrySet()) {
                Product p = entry.getKey();
                int qty = entry.getValue();
                double subtotal = p.getPrice() * qty;
                total += subtotal;
                sb.append(qty).append(" x ").append(p.getName())
                  .append(" - $").append(subtotal).append("\n");
            }
            sb.append("\nTotal: $").append(total);
            cartArea.setText(sb.toString());
        }
        
        JScrollPane scrollPane = new JScrollPane(cartArea);
        dialog.add(scrollPane);
        dialog.setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MarketplaceApp());
    }
}
