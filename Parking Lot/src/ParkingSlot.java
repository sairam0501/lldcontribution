public abstract class ParkingSlot {
         private int slotNumber;
         private Vehicle vehicle;
         private boolean isOccuppied;
         private String spotType;

         public ParkingSlot(int slotNumber,String spotType){
               this.slotNumber=slotNumber;
               this.spotType=spotType;
               this.isOccuppied=false;
         }

         public boolean checkIsOccuppied(){
                return  isOccuppied;
         }

         public abstract boolean canParkVehicle(Vehicle vehicle);

         public void parkVehicle(Vehicle vehicle){
             if(checkIsOccuppied()){
                 throw new IllegalArgumentException("slot is already occupied");
             }

             if(!canParkVehicle(vehicle)){
                 throw new IllegalArgumentException("Vehicle cannot be occupied in the slot");
             }

             this.vehicle=vehicle;
             this.isOccuppied=true;

         }

         public void vacate(){
               if(!isOccuppied){
                    System.out.println("slot is already occuppied");
               }
               this.vehicle=null;
               this.isOccuppied=false;
         }

         public Vehicle getVehicle(){
               return this.vehicle;
         }

         public String getSpotType() {
            return spotType;
         }

         public int getSlotNumber(){
                return slotNumber;
         }
}
