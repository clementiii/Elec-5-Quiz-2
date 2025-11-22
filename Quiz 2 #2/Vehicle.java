public abstract class Vehicle {
    private String licensePlate;
    private String driverName;
    private double baseFare;

    public Vehicle(String licensePlate, String driverName, double baseFare) {
        this.licensePlate = licensePlate;
        this.driverName = driverName;
        this.baseFare = baseFare;
    }

    public String getLicensePlate() {
        return licensePlate;
    }
    
    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }
    
    public String getDriverName() {
        return driverName;
    }
    
    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }
    
    public double getBaseFare() {
        return baseFare;
    }
    
    public void setBaseFare(double baseFare) {
        this.baseFare = baseFare;
    }

    public abstract double calculateFare(double distance);
    
    public abstract String getVehicleType();
}
