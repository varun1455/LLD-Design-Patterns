package VehicleRentalSystem.vehicles;

import java.util.Optional;

public class VehicleFactory {
    public static Vehicle createVehicle(Optional<String> vehicleType, String registrationNumber, String model, String licensePlate){
        VehicleType type = vehicleType.map(String::toUpperCase).map(VehicleType::valueOf).orElse(VehicleType.SEDAN);
        return switch (type) {
            case SUV -> new SUVVehicle(registrationNumber, model, licensePlate);
            case SEDAN -> new SedanVehicle(registrationNumber, model, licensePlate);
            case VAN -> new VanVehicle(registrationNumber, model, licensePlate);
            case LUXURY -> new LuxuryVehicle(registrationNumber, model, licensePlate);
            case HATCHBACK -> new HatchBackVehicle(registrationNumber, model, licensePlate);
            default -> new SedanVehicle(registrationNumber, model, licensePlate);
        };
    }

}
