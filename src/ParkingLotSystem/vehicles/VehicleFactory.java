package ParkingLotSystem.vehicles;

public class VehicleFactory {
    public static Vehicle createVehicle(String type, String licensePlate, String ownerName) {
        VehicleType vType = VehicleType.valueOf(type.toUpperCase());
        return switch (vType) {
            case CAR -> new CarVehicle(licensePlate, ownerName);
            case BIKE -> new BikeVehicle(licensePlate, ownerName);
            default -> throw new IllegalArgumentException("Type does not allowed");
        };
    }
}
