package VehicleRentalSystem.vehicles;

public class LuxuryVehicle extends Vehicle{
    public LuxuryVehicle(String registrationNumber, String model, String licensePlate) {
        super(registrationNumber, model, licensePlate, VehicleType.LUXURY);
    }
}
