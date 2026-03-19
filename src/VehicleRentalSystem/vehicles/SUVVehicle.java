package VehicleRentalSystem.vehicles;

public class SUVVehicle extends Vehicle{
    public SUVVehicle(String registrationNumber, String model, String licensePlate) {
        super(registrationNumber, model, licensePlate, VehicleType.SUV);
    }
}
