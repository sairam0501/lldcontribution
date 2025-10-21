public abstract class Vehicle {
       private String reservationNumber;
       private VehicleType vehicleType;
       private VehicleStatus vehicleStatus;
       private double basePrice;

       public Vehicle(String reservationNumber,VehicleType vehicleType,double basePrice){
              this.reservationNumber=reservationNumber;
              this.vehicleType=vehicleType;
              this.basePrice=basePrice;
              this.vehicleStatus=VehicleStatus.AVAILABLE;
       }

       public abstract double calculateRentFees(int duration);

       public double getBasePrice(){
             return basePrice;
       }

       public VehicleType getVehicleType(){
              return vehicleType;
       }

       public VehicleStatus getVehicleStatus(){
              return vehicleStatus;
       }
       public String getReservationNumber(){
             return reservationNumber;
       }

       public void setVehicleStatus(VehicleStatus status){
             vehicleStatus=status;
       }


}
