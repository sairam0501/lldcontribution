public class EconomyVehicle extends Vehicle{

        public EconomyVehicle(String reservationNumber,VehicleType vehicleType,double basePrice){
                  super(reservationNumber,vehicleType,basePrice);
        }

        public double calculateRentFees(int duration){
              return duration*getBasePrice();
        }
}
