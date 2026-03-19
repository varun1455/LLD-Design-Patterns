package VehicleRentalSystem.vehicles;

public class SedanVehicle extends Vehicle{
    public SedanVehicle(String registrationNumber, String model, String licensePlate) {
        super(registrationNumber, model, licensePlate, VehicleType.SEDAN);
    }
}
