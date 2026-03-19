package ParkingLotSystem.parkingLOTandSPOT;

import ParkingLotSystem.vehicles.Vehicle;
import ParkingLotSystem.vehicles.VehicleType;

public abstract class ParkingSpot {
    private int spotNumber;
    private VehicleType spotType;
    private Vehicle vehicle;
    private boolean isOccupied;


    protected ParkingSpot(int spotNumber, VehicleType spotType) {
        this.spotNumber = spotNumber;
        this.spotType = spotType;
        this.isOccupied = false;
    }

    public boolean getIsOccupied(){
        return isOccupied;
    }

    public void parkVehicle(Vehicle vehicle){
        this.vehicle = vehicle;
        this.isOccupied = true;
        vehicle.setIsParked(true);
        System.out.println("Spot " + spotNumber + " is occupied by " + vehicle.getType() + " " + vehicle.getLicensePlate());
    }

    public void vacantSpot(){
        if(!isOccupied){
            throw new IllegalStateException("Spot is already empty");
        }
        System.out.println(vehicle.getLicensePlate() +  " " + vehicle.getType() + " is now exited from Parking");
        this.vehicle.setIsParked(false);
        this.isOccupied = false;
        System.out.println("Spot " + spotNumber + " is now Vacant for " + spotType);


    }

    public VehicleType getSpotType(){
        return spotType;
    }
    public int getSpotNumber(){
        return spotNumber;
    }



}
