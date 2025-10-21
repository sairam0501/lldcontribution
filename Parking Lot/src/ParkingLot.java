import java.util.ArrayList;

public class ParkingLot {

      private ArrayList<ParkingSlot> parkingSlots;

      public ParkingLot(ArrayList<ParkingSlot> parkingSlots){
            this.parkingSlots=parkingSlots;
      }

      /*
  - Need to write the function where we need to find the parkingSlot and return the slot number for a specific vehicle to park
  - Need to write the functionality to vacate the vehicle
  - Need to find the available spot

     - spotType : "Car","Bike","Truck"
   */

      public ParkingSlot findAvailableSlot(String vechicleType){
            for(ParkingSlot parkingSlot: parkingSlots) {
                 if( !parkingSlot.checkIsOccuppied() && parkingSlot.getSpotType().equalsIgnoreCase(vechicleType)){
                       return parkingSlot;
                 }
            }
            return null;
      }


      public void parkVehicle(Vehicle vehicle){

               ParkingSlot availableSlot=findAvailableSlot(vehicle.getVehicleType());

               if(availableSlot!=null){
                       availableSlot.parkVehicle(vehicle);
                       System.out.println("Vehicle has parked successfully.");
               }
               else{
                     System.out.println("slot is not available for parking");
               }
      }

      public void vacateVehicle(ParkingSlot slot,Vehicle vehicle) {
            if(slot!=null && slot.checkIsOccuppied() && slot.getVehicle().equals(vehicle)){
                    slot.vacate();
                    System.out.println("Slot is successfully vacated for slot number:"+slot.getSlotNumber());
            }
            else {
                  System.out.println("vehicle is not successfully vacated.");
            }
      }

      // Method to find slot by the slot number

      public ParkingSlot getVechicleSlotNumber(int slotNumber){
            for(ParkingSlot parkingSlot: parkingSlots) {
                  if( parkingSlot.getSlotNumber()==slotNumber){
                        return parkingSlot;
                  }
            }
            return null;
      }


}
