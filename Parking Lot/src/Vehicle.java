public abstract class Vehicle {

    private String licenseNumber;
    private String vehicleType;
    private ParkingFeesStrategy parkingFeesStrategy;

    public Vehicle(String licenseNumber,String vehicleType,ParkingFeesStrategy parkingFeesStrategy){
           this.licenseNumber=licenseNumber;
           this.vehicleType=vehicleType;
           this.parkingFeesStrategy=parkingFeesStrategy;
    }

    public String getVehicleType(){
          return vehicleType;
    }
    public String  getLicenseNumber(){
          return licenseNumber;
    }

    public double calculateParkingFees(DurationType durationType, int duration){
           return parkingFeesStrategy.calculateParkingFees(vehicleType,durationType,duration);
    }

}
