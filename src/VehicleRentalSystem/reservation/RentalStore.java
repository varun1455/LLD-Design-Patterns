package VehicleRentalSystem.reservation;

import VehicleRentalSystem.vehicles.Vehicle;

import java.util.Date;
import java.util.List;
import java.util.Map;


/// In Rental store we have name of store and its location and we can add remove vehicles from store and find the
public class RentalStore {

    private int id;
    private String name;
    private Location location;
    private Map<String, Vehicle> vehicleMap;

    public void addVehicle(Vehicle vehicle){}

    public void removeVehicle(String registrationNumber){}

    public boolean isVehicleAvailable(String registrationNumber, Date startDate, Date endDate){
        return false;
    }

    public List<Vehicle> availableVehicles(Date startDate, Date endDate){
        return null;
    }

}
