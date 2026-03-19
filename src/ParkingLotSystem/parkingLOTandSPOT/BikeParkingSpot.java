package ParkingLotSystem.parkingLOTandSPOT;

import ParkingLotSystem.vehicles.Vehicle;
import ParkingLotSystem.vehicles.VehicleType;

public class BikeParkingSpot extends ParkingSpot{

    public BikeParkingSpot(int spotNumber) {
        super(spotNumber, VehicleType.BIKE);
    }

}
