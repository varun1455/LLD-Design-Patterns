package VehicleRentalSystem.vehicles;

import java.util.EnumMap;
import java.util.Map;

public class VehicleEnumBasedFactory {
    private static final Map<VehicleType, VehicleCreater> factoryEnumMap = new EnumMap<>(VehicleType.class);

    static {
        factoryEnumMap.put(VehicleType.SUV, SUVVehicle::new);
        factoryEnumMap.put(VehicleType.VAN, VanVehicle::new);
        factoryEnumMap.put(VehicleType.SEDAN, SedanVehicle::new);
        factoryEnumMap.put(VehicleType.LUXURY, LuxuryVehicle::new);
        factoryEnumMap.put(VehicleType.HATCHBACK, HatchBackVehicle::new);
    }

    public static Vehicle createVehicle(VehicleType type, String registrationNumber, String model, String licensePlate){
        VehicleCreater creater = factoryEnumMap.get(type);
        if(creater==null) {
            throw new IllegalArgumentException("Vehicle type unsupported");
        }
        return creater.create(registrationNumber, model, licensePlate);
    }
}
