import java.util.ArrayList;
import java.util.List;

// RideManager class to manage rides and demonstrate polymorphism
public class RideManager {
    
    private List<Vehicle> vehicles;
    private List<String> rideHistory;
    
    public RideManager() {
        vehicles = new ArrayList<>();
        rideHistory = new ArrayList<>();
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
        System.out.println("Added " + vehicle.getVehicleType() + " with license plate: " + vehicle.getLicensePlate());
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void simulateRide(Vehicle vehicle, double distance) {
        if (vehicle instanceof Rideable) {
            Rideable rideable = (Rideable) vehicle;

            if (vehicle instanceof Car) {
                ((Car) vehicle).setCurrentDistance(distance);
            } else if (vehicle instanceof Motorcycle) {
                ((Motorcycle) vehicle).setCurrentDistance(distance);
            } else if (vehicle instanceof Van) {
                ((Van) vehicle).setCurrentDistance(distance);
            }
            
            rideable.startRide();

            double fare = vehicle.calculateFare(distance);
            
            rideable.endRide();
            
            String breakdown = rideable.getFareBreakdown();
            rideHistory.add(breakdown);
            
            System.out.println("\n" + breakdown);
        }
    }

    public void printRideSummary() {
        System.out.println("\n===== RIDE SUMMARY =====");
        System.out.println("Total Rides: " + rideHistory.size());
        System.out.println("\nAll Ride Details:");
        for (int i = 0; i < rideHistory.size(); i++) {
            System.out.println("\nRide #" + (i + 1) + ":");
            System.out.println(rideHistory.get(i));
        }
    }

    public double getTotalRevenue() {
        double total = 0;
        for (Vehicle v : vehicles) {

        }
        return total;
    }
    
    public List<String> getRideHistory() {
        return rideHistory;
    }

    public void clearHistory() {
        rideHistory.clear();
    }
}
