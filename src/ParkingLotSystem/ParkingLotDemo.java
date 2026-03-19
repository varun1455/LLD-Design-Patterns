package ParkingLotSystem;

import ParkingLotSystem.parkingLOTandSPOT.*;
import ParkingLotSystem.parkingTicketandFee.ParkingTicket;
import ParkingLotSystem.parkingTicketandFee.ParkingTicketFactory;
import ParkingLotSystem.parkingTicketandFee.PeakHourFeeStrategy;
import ParkingLotSystem.vehicles.Vehicle;
import ParkingLotSystem.vehicles.VehicleFactory;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ParkingLotDemo {
    public static void main(String[] args) {
        List<ParkingSpot>parkingSpots = new ArrayList<>();
        parkingSpots.add(ParkingSpotFactory.createParkingSpot("bike", 4));
        parkingSpots.add(ParkingSpotFactory.createParkingSpot("car",1));
        parkingSpots.add(ParkingSpotFactory.createParkingSpot("car",7));
        parkingSpots.add(ParkingSpotFactory.createParkingSpot("bike",2));
        parkingSpots.add(ParkingSpotFactory.createParkingSpot("bike",3));
        parkingSpots.add(ParkingSpotFactory.createParkingSpot("bike",5));
        parkingSpots.add(ParkingSpotFactory.createParkingSpot("car",6));

        ParkingLot parkingLot = new ParkingLot(parkingSpots);

        Vehicle v1 = VehicleFactory.createVehicle("bike", "DL123", "Tiger");
        Vehicle v2 = VehicleFactory.createVehicle("bike", "TS421", "Karan");
        Vehicle v3 = VehicleFactory.createVehicle("bike", "UP990", "Suresh");
        Vehicle v4 = VehicleFactory.createVehicle("car", "HR001", "Raj");
        Vehicle v5 = VehicleFactory.createVehicle("car", "PUN8300", "Harman");
        Vehicle v6 = VehicleFactory.createVehicle("car", "MUM9122", "Simran");
        Vehicle v7 = VehicleFactory.createVehicle("car", "DL444", "Yuvraj");


        ParkingSpot carSpot1 = parkingLot.parkVehicle(v4);
        ParkingSpot bikeSpot2 = parkingLot.parkVehicle(v2);
        ParkingSpot carSpot3 = parkingLot.findAvailableSpot(v5);
        carSpot3.parkVehicle(v5);
        ParkingSpot bikeSpot4 = parkingLot.parkVehicle(v1);
        ParkingSpot carSpot5 = parkingLot.parkVehicle(v6);
        ParkingSpot carSpot6 = parkingLot.parkVehicle(v7);
        ParkingSpot bikeSpot7 = parkingLot.parkVehicle(v3);
        ParkingSpot bikeSpot8 = parkingLot.parkVehicle(v3);
        carSpot1.vacantSpot();

        LocalDateTime entry = LocalDateTime.of(2026, 2, 1, 11, 34);
        LocalDateTime exit = LocalDateTime.of(2026,2,1,19,13);
        ParkingTicket t1 = ParkingTicketFactory.createParkingTicket(v4 ,entry, exit, new PeakHourFeeStrategy());
        System.out.println(t1.getBillAmount() + " " + v4.getOwnerName() + " had to Pay for parking " + v4.getType());














    }
}
