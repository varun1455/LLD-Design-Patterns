package VehicleRentalSystem.reservation;

import VehicleRentalSystem.vehicles.Vehicle;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReservationManager {
    private Map<Integer, Reservation> reservations;
    private int reservationid;

    public ReservationManager(){
        this.reservations = new HashMap<>();
        reservationid= 0;
    }
    public Reservation getReservations(int reservationid) {
        return reservations.get(reservationid);
    }

    public int getReservationid() {
        return reservationid;
    }

    public Reservation createReservation(User user, Vehicle vehicle, RentalStore pickupStore,
                                         RentalStore dropStore, Date startDate, Date endDate){
        Reservation reservation = new Reservation(++reservationid, user, vehicle, pickupStore, dropStore, startDate, endDate);
        reservations.put(reservation.getId(), reservation);
        user.addReservation(reservation);
        return reservation;
    }

    public void confirmReservation(int reservationid){
        Reservation reservation = reservations.get(reservationid);
        if(reservation!=null){
            reservation.confirmReservation();
        }

    }

    public void startRental(int reservationid){
        Reservation reservation = reservations.get(reservationid);
        if(reservation!=null){
            reservation.startRental();
        }
    }
    public void completeRental(int reservationid){
        Reservation reservation = reservations.get(reservationid);
        if(reservation!=null){
            reservation.endRental();
        }
    }
    
    public void cancelReservation(int reservationid){
        Reservation reservation = reservations.get(reservationid);
        if(reservation!=null){
            reservation.cancelledReservation();
        }
    }
    

    



}
