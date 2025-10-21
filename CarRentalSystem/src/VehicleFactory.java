/*
   Vehicle Factory pattern creation of vehicle is static function.
 */

public class VehicleFactory {

         public static Vehicle creteVehicle(VehicleType vehicleType,String reservationNumber,double basePrice){
                 switch (vehicleType){
                     case ECONOMY:
                         return new EconomyVehicle(reservationNumber,vehicleType,basePrice);

                     case SUV: return new SuvVehicle(reservationNumber,vehicleType,basePrice);
                 }

               throw  new IllegalAccessError();
         }

}
