package ParkingLotSystem.vehicles;

public abstract class Vehicle {
    private VehicleType vehicleType;
    private String licensePlate;
    private String ownerName;
    private boolean isParked;

    protected Vehicle(VehicleType vehicleType, String licensePlate, String ownerName){
        this.vehicleType = vehicleType;
        this.licensePlate = licensePlate;
        this.ownerName = ownerName;
        this.isParked = false;
    }

    public VehicleType getType(){
        return  vehicleType;
    }
    public  String getLicensePlate(){
        return licensePlate;
    }
    public  String getOwnerName(){
        return ownerName;
    }
    public void setIsParked(boolean isParked){
        this.isParked = isParked;
    }
    public boolean getIsParked(){
        return isParked;
    }
}
