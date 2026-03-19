package ParkingLotSystem.parkingTicketandFee;

import ParkingLotSystem.vehicles.Vehicle;

import java.time.LocalDateTime;

public class ParkingTicketFactory {
    public static ParkingTicket createParkingTicket(Vehicle v, LocalDateTime at, LocalDateTime et, ParkingFeeStrategy parkingFeeStrategy){
        return new ParkingTicket(v, at, et, parkingFeeStrategy);
    }
}
