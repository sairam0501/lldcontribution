public class VehicleFactory {

    public static Vehicle createVehicle(String licenseNumber,String vehicleType,ParkingFeesStrategy parkingFeesStrategy){
         if(vehicleType.equalsIgnoreCase("Car")){
               return new CarVehicle(licenseNumber,vehicleType,parkingFeesStrategy);
         }
         else if(vehicleType.equalsIgnoreCase("Bike")){
               return new BikeVehicle(licenseNumber,vehicleType,parkingFeesStrategy);
         }

         return new OtherVehicle(licenseNumber,vehicleType,parkingFeesStrategy);
    }

}
