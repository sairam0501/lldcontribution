import java.util.*;
/*
  compareTo for strings
  (a,b)-> a-b
 */

public class RentalStore {

        private  int id;
        private Location location;
        private String name;
        private HashMap<String,Vehicle> vehicleMap; // The vehicle is associated with the registration number as a key

        public RentalStore(Location location,String name){
              this.location=location;
              this.name=name;
              vehicleMap=new HashMap<>();
        }

        public Vehicle getVechicle(String registrationNumber){
               return vehicleMap.get(registrationNumber);
        }

        public List<Vehicle> getAvailableVehicle(){
               List<Vehicle> lis=new ArrayList<>();
               for(Map.Entry<String,Vehicle> entry: vehicleMap.entrySet()){
                      Vehicle v=entry.getValue();
                      if(v.getVehicleStatus()==VehicleStatus.AVAILABLE){
                          lis.add(v);
                      }
               }

               return lis;
        }
        public void removeVehicle(Vehicle vehicle){
              vehicleMap.remove(vehicle.getReservationNumber());
        }

}
