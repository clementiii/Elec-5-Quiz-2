public class Motorcycle extends Vehicle implements Rideable {
    
    private boolean isRiding;
    private double currentDistance;
    
    public Motorcycle(String licensePlate, String driverName, double baseFare) {
        super(licensePlate, driverName, baseFare);
        this.isRiding = false;
        this.currentDistance = 0;
    }
    
    @Override
    public double calculateFare(double distance) {
        return getBaseFare() + (distance * 8.0);
    }
    
    @Override
    public String getVehicleType() {
        return "Motorcycle";
    }
    
    @Override
    public void startRide() {
        isRiding = true;
        System.out.println("Motorcycle ride started with driver: " + getDriverName());
    }
    
    @Override
    public void endRide() {
        isRiding = false;
        System.out.println("Motorcycle ride ended.");
    }
    
    @Override
    public String getFareBreakdown() {
        String breakdown = "=== MOTORCYCLE FARE BREAKDOWN ===\n";
        breakdown += "License Plate: " + getLicensePlate() + "\n";
        breakdown += "Driver: " + getDriverName() + "\n";
        breakdown += "Base Fare: ₱" + getBaseFare() + "\n";
        breakdown += "Distance: " + currentDistance + " km\n";
        breakdown += "Rate: ₱8.00 per km\n";
        breakdown += "Distance Fare: ₱" + (currentDistance * 8.0) + "\n";
        breakdown += "Total Fare: ₱" + calculateFare(currentDistance) + "\n";
        return breakdown;
    }
    
    public void setCurrentDistance(double distance) {
        this.currentDistance = distance;
    }
}
