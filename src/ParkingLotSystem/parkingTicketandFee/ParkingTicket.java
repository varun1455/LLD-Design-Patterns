package ParkingLotSystem.parkingTicketandFee;

import ParkingLotSystem.vehicles.Vehicle;

import java.time.Duration;
import java.time.LocalDateTime;

public class ParkingTicket {
    private static int nextId = 0;
    private Vehicle vehicle;
    private String ticketId;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    private ParkingFeeStrategy parkingFeeStrategy;

    public ParkingTicket(Vehicle vehicle, LocalDateTime entryTime, LocalDateTime exitTime, ParkingFeeStrategy parkingFeeStrategy) {
        this.vehicle = vehicle;
        this.ticketId = "ticket" + (++nextId);
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        this.parkingFeeStrategy = parkingFeeStrategy;
    }

    public long calulcateDuration(){
        return Duration.between(entryTime, exitTime).toHours();
    }
    public Vehicle getVehicle(){
        return this.vehicle;
    }

    public double getBillAmount(){
        return parkingFeeStrategy.calculateFee(this);
    }


}
