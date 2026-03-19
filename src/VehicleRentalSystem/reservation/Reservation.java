package VehicleRentalSystem.reservation;

import VehicleRentalSystem.vehicles.Vehicle;
import VehicleRentalSystem.vehicles.VehicleStatus;

import java.util.Date;

public class Reservation {
    private int id;
    private User user;
    private Vehicle vehicle;
    private RentalStore pickupStore;
    private RentalStore dropStore;
    private Date startDate;
    private Date endDate;
    private ReservationStatus reservationStatus;
    private double totalAmount;

    public Reservation(int id, User user, Vehicle vehicle, RentalStore pickupStore, RentalStore dropStore, Date startDate, Date endDate) {
        this.id = id;
        this.user = user;
        this.vehicle = vehicle;
        this.pickupStore = pickupStore;
        this.dropStore = dropStore;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reservationStatus = ReservationStatus.PENDING;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public int getId() {
        return id;
    }

    public void confirmReservation(){
        if(reservationStatus==ReservationStatus.PENDING){
            reservationStatus = ReservationStatus.CONFIRMED;
            vehicle.setVehicleStatus(VehicleStatus.RESERVED);
        }
    }

    public void startRental(){
        if(reservationStatus==ReservationStatus.CONFIRMED){
            reservationStatus = ReservationStatus.IN_PROGRESS;
            vehicle.setVehicleStatus(VehicleStatus.RENTED);
        }
    }

    public void endRental(){
        if(reservationStatus==ReservationStatus.IN_PROGRESS){
            reservationStatus = ReservationStatus.COMPLETED;
            vehicle.setVehicleStatus(VehicleStatus.AVAILABLE);
        }
    }

    public void cancelledReservation(){
        if(reservationStatus==ReservationStatus.PENDING || reservationStatus==ReservationStatus.CONFIRMED){
            reservationStatus=ReservationStatus.CANCELLED;
            vehicle.setVehicleStatus(VehicleStatus.AVAILABLE);

        }
    }
}
