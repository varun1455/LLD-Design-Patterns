package VehicleRentalSystem.vehicles;

public class VanVehicle extends Vehicle{

    public VanVehicle(String registrationNumber, String model, String licensePlate) {
        super(registrationNumber, model, licensePlate, VehicleType.VAN);
    }
}
