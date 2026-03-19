package VehicleRentalSystem.vehicles;

public class HatchBackVehicle extends Vehicle{
    protected HatchBackVehicle(String registrationNumber, String model, String licensePlate) {
        super(registrationNumber, model, licensePlate, VehicleType.HATCHBACK);
    }
}
