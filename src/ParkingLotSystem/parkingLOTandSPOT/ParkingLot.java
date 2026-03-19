package ParkingLotSystem.parkingLOTandSPOT;

import ParkingLotSystem.vehicles.Vehicle;

import java.util.List;

public class ParkingLot {
    private List<ParkingSpot> parkingSpots;



    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public ParkingLot(List<ParkingSpot>parkingSpots){
        this.parkingSpots = parkingSpots;
    }

    public ParkingSpot findAvailableSpot(Vehicle vehicle){

        if(vehicle.getIsParked()){
            System.out.println(vehicle.getType() + " " + vehicle.getLicensePlate() + " is already parked");
            return null;
        }
        for(ParkingSpot ps : parkingSpots){
           if(!ps.getIsOccupied() && ps.getSpotType().equals(vehicle.getType())){
               System.out.println("Spot " + ps.getSpotNumber() + " is available for " + ps.getSpotType());
               return ps;
           }
        }
        System.out.println("NO Empty Spot is available for " + vehicle.getType());
        return null;
    }

    public ParkingSpot parkVehicle(Vehicle vehicle){
        ParkingSpot spot = findAvailableSpot(vehicle);
        if(spot != null) spot.parkVehicle(vehicle);
        return spot;
    }

    public void vacantSpot(ParkingSpot parkingSpot){
        if(parkingSpot!=null && parkingSpot.getIsOccupied()){
            parkingSpot.vacantSpot();
        }
    }


}
