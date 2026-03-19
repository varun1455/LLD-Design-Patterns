package ParkingLotSystem.parkingLOTandSPOT;

import ParkingLotSystem.vehicles.Vehicle;
import ParkingLotSystem.vehicles.VehicleType;

public class CarParkingSpot extends ParkingSpot{
    public CarParkingSpot(int spotNumber) {
        super(spotNumber, VehicleType.CAR );
    }

}
