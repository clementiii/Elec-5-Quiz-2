import javax.swing.*;
import java.awt.*;

public class RideSharingApp extends JFrame {
    
    private RideManager rideManager;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JComboBox<String> vehicleSelectCombo;
    
    public RideSharingApp() {
        rideManager = new RideManager();
        
        setTitle("Ride Sharing System");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        mainPanel.add(createMainMenu(), "menu");
        mainPanel.add(createRegisterPanel(), "register");
        mainPanel.add(createBookRidePanel(), "book");
        
        add(mainPanel);
        setVisible(true);
    }
    
    private JPanel createMainMenu() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel titleLabel = new JLabel("Ride Sharing System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridy = 0;
        panel.add(titleLabel, gbc);
        
        JButton registerBtn = new JButton("Register Vehicle");
        registerBtn.setPreferredSize(new Dimension(200, 40));
        registerBtn.addActionListener(e -> cardLayout.show(mainPanel, "register"));
        gbc.gridy = 1;
        panel.add(registerBtn, gbc);
        
        JButton bookRideBtn = new JButton("Book a Ride");
        bookRideBtn.setPreferredSize(new Dimension(200, 40));
        bookRideBtn.addActionListener(e -> cardLayout.show(mainPanel, "book"));
        gbc.gridy = 2;
        panel.add(bookRideBtn, gbc);
        
        JButton summaryBtn = new JButton("View Summary");
        summaryBtn.setPreferredSize(new Dimension(200, 40));
        summaryBtn.addActionListener(e -> showSummary());
        gbc.gridy = 3;
        panel.add(summaryBtn, gbc);
        
        JButton exitBtn = new JButton("Exit");
        exitBtn.setPreferredSize(new Dimension(200, 40));
        exitBtn.addActionListener(e -> System.exit(0));
        gbc.gridy = 4;
        panel.add(exitBtn, gbc);
        
        return panel;
    }
    
    private JPanel createRegisterPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        
        formPanel.add(new JLabel("Vehicle Type:"));
        JComboBox<String> vehicleTypeCombo = new JComboBox<>(new String[]{"Car", "Motorcycle", "Van"});
        formPanel.add(vehicleTypeCombo);
        
        formPanel.add(new JLabel("License Plate:"));
        JTextField licensePlateField = new JTextField();
        formPanel.add(licensePlateField);
        
        formPanel.add(new JLabel("Driver Name:"));
        JTextField driverNameField = new JTextField();
        formPanel.add(driverNameField);
        
        formPanel.add(new JLabel("Base Fare (₱):"));
        JTextField baseFareField = new JTextField("50");
        formPanel.add(baseFareField);
        
        JButton addButton = new JButton("Add Vehicle");
        addButton.addActionListener(e -> {
            try {
                String type = (String) vehicleTypeCombo.getSelectedItem();
                String license = licensePlateField.getText();
                String driver = driverNameField.getText();
                double baseFare = Double.parseDouble(baseFareField.getText());
                
                if (license.isEmpty() || driver.isEmpty()) {
                    JOptionPane.showMessageDialog(this, 
                        "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Vehicle vehicle = null;
                
                switch (type) {
                    case "Car":
                        vehicle = new Car(license, driver, baseFare);
                        break;
                    case "Motorcycle":
                        vehicle = new Motorcycle(license, driver, baseFare);
                        break;
                    case "Van":
                        vehicle = new Van(license, driver, baseFare);
                        break;
                }
                
                rideManager.addVehicle(vehicle);
                vehicleSelectCombo.addItem(type + " - " + license + " (" + driver + ")");
                
                JOptionPane.showMessageDialog(this,
                    "Vehicle registered successfully!\n\nType: " + type + "\nLicense: " + license + "\nDriver: " + driver,
                    "Success", JOptionPane.INFORMATION_MESSAGE);

                licensePlateField.setText("");
                driverNameField.setText("");
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Invalid base fare amount!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        formPanel.add(addButton);
        
        JButton backButton = new JButton("Back to Menu");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "menu"));
        formPanel.add(backButton);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createBookRidePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        
        formPanel.add(new JLabel("Select Vehicle:"));
        vehicleSelectCombo = new JComboBox<>();
        formPanel.add(vehicleSelectCombo);
        
        formPanel.add(new JLabel("Distance (km):"));
        JTextField distanceField = new JTextField("10");
        formPanel.add(distanceField);
        
        formPanel.add(new JLabel("Passengers (Van only):"));
        JTextField passengersField = new JTextField("1");
        formPanel.add(passengersField);
        
        JButton rideButton = new JButton("Start Ride");
        rideButton.addActionListener(e -> {
            try {
                int selectedIndex = vehicleSelectCombo.getSelectedIndex();
                if (selectedIndex < 0) {
                    JOptionPane.showMessageDialog(this,
                        "Please select a vehicle first!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                Vehicle vehicle = rideManager.getVehicles().get(selectedIndex);
                double distance = Double.parseDouble(distanceField.getText());

                if (vehicle instanceof Van) {
                    int passengers = Integer.parseInt(passengersField.getText());
                    ((Van) vehicle).setPassengers(passengers);
                    ((Van) vehicle).setCurrentDistance(distance);
                } else if (vehicle instanceof Car) {
                    ((Car) vehicle).setCurrentDistance(distance);
                } else if (vehicle instanceof Motorcycle) {
                    ((Motorcycle) vehicle).setCurrentDistance(distance);
                }
                
                if (vehicle instanceof Rideable) {
                    Rideable rideable = (Rideable) vehicle;
                    rideable.startRide();

                    String breakdown = rideable.getFareBreakdown();
                    
                    JOptionPane.showMessageDialog(this,
                        breakdown, "Ride Complete", JOptionPane.INFORMATION_MESSAGE);
                    
                    rideable.endRide();
                    
                    rideManager.getRideHistory().add(breakdown);
                }
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Invalid distance or passenger count!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        formPanel.add(rideButton);
        
        JButton backButton = new JButton("Back to Menu");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "menu"));
        formPanel.add(backButton);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        return panel;
    }

    private void showSummary() {
        String summary = "Total vehicles registered: " + rideManager.getVehicles().size() + "\n";
        summary += "Total rides completed: " + rideManager.getRideHistory().size();
        JOptionPane.showMessageDialog(this, summary, "Summary", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RideSharingApp());
    }
}
