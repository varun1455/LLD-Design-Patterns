package ParkingLotSystem.parkingTicketandFee;

import static ParkingLotSystem.vehicles.VehicleType.CAR;

public class PeakHourFeeStrategy implements ParkingFeeStrategy{
    @Override
    public double calculateFee(ParkingTicket parkingTicket) {
        long hours = parkingTicket.calulcateDuration();
        if(parkingTicket.getVehicle().getType()==CAR){
            return hours*40.00;
        }
        else{
            return hours*20.00;
        }
    }
}
