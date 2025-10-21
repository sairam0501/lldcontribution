public class SuvVehicle extends Vehicle {
    public SuvVehicle(String reservationNumber,VehicleType vehicleType,double basePrice){
        super(reservationNumber,vehicleType,basePrice);
    }

    public double calculateRentFees(int duration){
        return duration*getBasePrice();
    }
}
