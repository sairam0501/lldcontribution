import java.util.HashMap;

/*
   This is a singleton class

 */
public class RentalSystem {

         private static RentalSystem instance=null;
         private HashMap<Integer,User> users; // This stores the user Id and corresponding users
         private ReservationController reservationController;
         private VehicleFactory vehicleFactory;
         private int nextUserId;
         private Payment payment;


         private RentalSystem(){
               users=new HashMap<>();
               reservationController=new ReservationController();
               nextUserId=1;
               vehicleFactory=new VehicleFactory();
               payment=new Payment();
         }
         public static synchronized RentalSystem getRentalInstance(){
                if (instance==null){
                      instance=new RentalSystem();
                }
                return instance;
         }
         /*
            Functionalities need to write.
              1.registerUser
              2.Add a reservation
              3.Add a vehicle
          */


}
