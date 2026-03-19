package VehicleRentalSystem.vehicles;

public interface VehicleCreater {
   Vehicle create(String registrationNumber, String model, String licensePlate);
}
