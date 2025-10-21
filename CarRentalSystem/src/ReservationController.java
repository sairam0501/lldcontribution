import java.util.Date;
import java.util.HashMap;

public class ReservationController {

     private HashMap<Integer,Reservation>  reservationHashMap; // stores the reservations that we have done.
     int nextReservationId;

     public ReservationController(){
              nextReservationId=1;
              HashMap<Integer,Reservation> reservationHashMap=new HashMap<>();
     }

     public Reservation addReservation(int id, Vehicle vehicle, User user, RentalStore pickStore, RentalStore returnStore, Date startDate, Date endDate){
               Reservation r=new Reservation(nextReservationId, vehicle, user, pickStore, returnStore, startDate, endDate);
               reservationHashMap.put(nextReservationId,r);
               nextReservationId++;
               return r;
     }

     public void confirmReservation(int id){
           Reservation r=reservationHashMap.get(id);
           if(r!=null){
                r.confirmReservation();
           }
     }

     public void startRental(int id){
         Reservation r=reservationHashMap.get(id);
         if(r!=null){
             r.startRental();
         }
     }

     public void completeRental(int id){
         Reservation r=reservationHashMap.get(id);
         if(r!=null){
             r.completeRental();
         }
     }
     public void cancelReservation(int id){
         Reservation r=reservationHashMap.get(id);
         if(r!=null){
             r.cancelReservation();
         }
     }
     public Reservation getReservation(int id){
           return reservationHashMap.get(id);
     }


}
