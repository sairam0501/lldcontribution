/*
  Calculate the parking fee structure based on premium and basic hours
*/

public interface ParkingFeesStrategy {

      public double calculateParkingFees(String vechicleType,DurationType durationType,int duration);
}
