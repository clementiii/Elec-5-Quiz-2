public class Van extends Vehicle implements Rideable {
    
    private boolean isRiding;
    private double currentDistance;
    private int passengers;
    
    public Van(String licensePlate, String driverName, double baseFare) {
        super(licensePlate, driverName, baseFare);
        this.isRiding = false;
        this.currentDistance = 0;
        this.passengers = 1;
    }

    @Override
    public double calculateFare(double distance) {
        double distanceFare = distance * 20.0;
        double passengerSurcharge = (passengers - 1) * 10.0;
        return getBaseFare() + distanceFare + passengerSurcharge;
    }
    
    @Override
    public String getVehicleType() {
        return "Van";
    }
    
    @Override
    public void startRide() {
        isRiding = true;
        System.out.println("Van ride started with driver: " + getDriverName() + " | Passengers: " + passengers);
    }
    
    @Override
    public void endRide() {
        isRiding = false;
        System.out.println("Van ride ended.");
    }
    
    @Override
    public String getFareBreakdown() {
        String breakdown = "=== VAN FARE BREAKDOWN ===\n";
        breakdown += "License Plate: " + getLicensePlate() + "\n";
        breakdown += "Driver: " + getDriverName() + "\n";
        breakdown += "Base Fare: ₱" + getBaseFare() + "\n";
        breakdown += "Distance: " + currentDistance + " km\n";
        breakdown += "Rate: ₱20.00 per km\n";
        breakdown += "Distance Fare: ₱" + (currentDistance * 20.0) + "\n";
        breakdown += "Passengers: " + passengers + "\n";
        breakdown += "Passenger Surcharge: ₱" + ((passengers - 1) * 10.0) + "\n";
        breakdown += "Total Fare: ₱" + calculateFare(currentDistance) + "\n";
        return breakdown;
    }
    
    public void setCurrentDistance(double distance) {
        this.currentDistance = distance;
    }
    
    public void setPassengers(int passengers) {
        this.passengers = passengers;
    }
    
    public int getPassengers() {
        return passengers;
    }
}
