package ParkingLotSystem.parkingLOTandSPOT;

import ParkingLotSystem.vehicles.VehicleType;

public class ParkingSpotFactory {
    public static ParkingSpot createParkingSpot(String type, int spotNumber){
        VehicleType parkingSpotType = VehicleType.valueOf(type.toUpperCase());
        return switch (parkingSpotType) {
            case CAR -> new CarParkingSpot(spotNumber);
            case BIKE -> new BikeParkingSpot(spotNumber);
            default -> throw new IllegalArgumentException("Spot type is not valid");
        };
    }
}
