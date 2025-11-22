import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RideSharingApp extends JFrame {
    
    private RideManager rideManager;
    private JTextArea outputArea;
    private JComboBox<String> vehicleTypeCombo;
    private JTextField licensePlateField;
    private JTextField driverNameField;
    private JTextField baseFareField;
    private JTextField distanceField;
    private JTextField passengersField;
    private JComboBox<String> vehicleSelectCombo;
    
    public RideSharingApp() {
        rideManager = new RideManager();
        
        setTitle("Ride Sharing System - OOP Demo");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        
        JPanel topPanel = createTopPanel();
        JPanel centerPanel = createCenterPanel();
        JPanel bottomPanel = createBottomPanel();
        
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
        
        setVisible(true);
    }

    private JPanel createTopPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Add Vehicle (Demonstrates Encapsulation & Polymorphism)"));
        
        panel.add(new JLabel("Vehicle Type:"));
        vehicleTypeCombo = new JComboBox<>(new String[]{"Car", "Motorcycle", "Van"});
        panel.add(vehicleTypeCombo);
        
        panel.add(new JLabel("License Plate:"));
        licensePlateField = new JTextField();
        panel.add(licensePlateField);
        
        panel.add(new JLabel("Driver Name:"));
        driverNameField = new JTextField();
        panel.add(driverNameField);
        
        panel.add(new JLabel("Base Fare (₱):"));
        baseFareField = new JTextField("50");
        panel.add(baseFareField);
        
        JButton addButton = new JButton("Add Vehicle");
        addButton.addActionListener(new AddVehicleListener());
        panel.add(addButton);
        
        JButton clearButton = new JButton("Clear Output");
        clearButton.addActionListener(e -> outputArea.setText(""));
        panel.add(clearButton);
        
        return panel;
    }

    private JPanel createCenterPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Output (Shows Dynamic Method Dispatch)"));
        
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }

    private JPanel createBottomPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Simulate Ride (Interface & Abstraction Demo)"));
        
        panel.add(new JLabel("Select Vehicle:"));
        vehicleSelectCombo = new JComboBox<>();
        panel.add(vehicleSelectCombo);
        
        panel.add(new JLabel("Distance (km):"));
        distanceField = new JTextField("10");
        panel.add(distanceField);
        
        panel.add(new JLabel("Passengers (Van only):"));
        passengersField = new JTextField("1");
        panel.add(passengersField);
        
        JButton rideButton = new JButton("Start Ride");
        rideButton.addActionListener(new SimulateRideListener());
        panel.add(rideButton);
        
        JButton summaryButton = new JButton("Show Summary");
        summaryButton.addActionListener(e -> showSummary());
        panel.add(summaryButton);
        
        return panel;
    }

    class AddVehicleListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String type = (String) vehicleTypeCombo.getSelectedItem();
                String license = licensePlateField.getText();
                String driver = driverNameField.getText();
                double baseFare = Double.parseDouble(baseFareField.getText());
                
                if (license.isEmpty() || driver.isEmpty()) {
                    outputArea.append("ERROR: Please fill all fields!\n");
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
                
                outputArea.append("✓ Added " + type + " | License: " + license + " | Driver: " + driver + "\n");
                outputArea.append("  Demonstrates ENCAPSULATION: Private fields accessed via getters\n");
                outputArea.append("  Demonstrates POLYMORPHISM: Vehicle reference holds " + type + " object\n\n");

                licensePlateField.setText("");
                driverNameField.setText("");
                
            } catch (NumberFormatException ex) {
                outputArea.append("ERROR: Invalid base fare amount!\n");
            }
        }
    }

    class SimulateRideListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                int selectedIndex = vehicleSelectCombo.getSelectedIndex();
                if (selectedIndex < 0) {
                    outputArea.append("ERROR: Please select a vehicle first!\n");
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
                
                outputArea.append("\n========================================\n");
                outputArea.append("Starting ride simulation...\n");
                outputArea.append("Demonstrates INTERFACE: Rideable methods called\n");
                outputArea.append("Demonstrates ABSTRACTION: calculateFare() is abstract in Vehicle\n");
                outputArea.append("========================================\n\n");

                if (vehicle instanceof Rideable) {
                    Rideable rideable = (Rideable) vehicle;
                    rideable.startRide();
                    
                    outputArea.append("\n>> Calculating fare using POLYMORPHISM...\n");
                    outputArea.append(">> Each vehicle type has different calculation!\n\n");

                    String breakdown = rideable.getFareBreakdown();
                    outputArea.append(breakdown + "\n");
                    
                    rideable.endRide();
                    
                    rideManager.getRideHistory().add(breakdown);
                }
                
            } catch (NumberFormatException ex) {
                outputArea.append("ERROR: Invalid distance or passenger count!\n");
            }
        }
    }

    private void showSummary() {
        outputArea.append("\n" + "=".repeat(50) + "\n");
        outputArea.append("RIDE SUMMARY\n");
        outputArea.append("=".repeat(50) + "\n");
        outputArea.append("Total vehicles: " + rideManager.getVehicles().size() + "\n");
        outputArea.append("Total rides: " + rideManager.getRideHistory().size() + "\n");
        outputArea.append("\n>> This demonstrates ENCAPSULATION:\n");
        outputArea.append("   Data is protected and accessed through methods\n\n");
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RideSharingApp());
    }
}
