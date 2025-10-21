import java.util.Date;
 /*
    Need to reserve the vehicle from startDate to endDate for a specific user of a specific rental location.
  */
public class Reservation {
      private int id;
      private Vehicle vehicle;
      private User user;
      private RentalStore pickStore;
      private RentalStore returnStore;
      private Date startDate;
      private Date endDate;
      private ReservationStatus status;
      private double totalAmount;

      public Reservation(int id,Vehicle vehicle,User user,RentalStore pickStore,RentalStore returnStore,Date startDate,Date endDate){
              this.id=id;
              this.vehicle=vehicle;
              this.user=user;
              this.pickStore=pickStore;
              this.returnStore=returnStore;
              this.startDate=startDate;
              this.endDate=endDate;
              this.status=ReservationStatus.PENDING;
              /*
                TODO:
                  1.calculate rent amount based on start-time and end-time
               */
      }

      public void confirmReservation(){
          if(status==ReservationStatus.PENDING){
               status=ReservationStatus.CONFIRMED;
               vehicle.setVehicleStatus(VehicleStatus.RESERVED);
          }
      }

      public void startRental(){
          if(status==ReservationStatus.CONFIRMED){
                status=ReservationStatus.IN_PROGRESS;
                vehicle.setVehicleStatus(VehicleStatus.RENTED);
          }
      }

      public void completeRental(){
             if(status==ReservationStatus.IN_PROGRESS){
                  status=ReservationStatus.COMPLETED;
                  vehicle.setVehicleStatus(VehicleStatus.AVAILABLE);
             }
      }

      public void cancelReservation(){
            if(status==ReservationStatus.PENDING || status==ReservationStatus.CONFIRMED){
                 status=ReservationStatus.CANCELED;
                 vehicle.setVehicleStatus(VehicleStatus.AVAILABLE);
            }
      }

      public int getId(){
           return id;
      }

     public double getTotalAmount() {
         return totalAmount;
     }
 }
