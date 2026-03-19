package ParkingLotSystem.parkingTicketandFee;

import static ParkingLotSystem.vehicles.VehicleType.CAR;

public class BasicHourFeeStrategy implements ParkingFeeStrategy{

    @Override
    public double calculateFee(ParkingTicket parkingTicket) {
        long hours = parkingTicket.calulcateDuration();
        if(parkingTicket.getVehicle().getType()==CAR){
            return hours*20.00;
        }
        else{
            return hours*10.00;
        }
    }
}
