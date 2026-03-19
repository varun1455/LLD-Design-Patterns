package VehicleRentalSystem.vehicles;

public abstract class Vehicle {
    private String registrationNumber;
    private String model;
    private String licensePlate;
    private VehicleType vehicleType;
    private VehicleStatus vehicleStatus;

    protected Vehicle(String registrationNumber, String model, String licensePlate, VehicleType vehicleType) {
        this.registrationNumber = registrationNumber;
        this.model = model;
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
        this.vehicleStatus = VehicleStatus.AVAILABLE;
    }

    public void setVehicleStatus(VehicleStatus vehicleStatus) {
        this.vehicleStatus = vehicleStatus;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getModel() {
        return model;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public VehicleStatus getVehicleStatus() {
        return vehicleStatus;
    }
}
