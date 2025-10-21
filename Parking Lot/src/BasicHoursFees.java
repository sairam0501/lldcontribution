public class BasicHoursFees implements ParkingFeesStrategy{

    public double calculateParkingFees(String vechicleType,DurationType durationType,int duration){

         switch (vechicleType.toLowerCase()){
             case "car":
                 return durationType==DurationType.HOURS ? duration*15.0 : duration*15.0*24;
             case "bike":
                 return durationType==DurationType.HOURS ? duration*8.0 : duration*8.0*24;
             case "auto":
                 return durationType==DurationType.HOURS ? duration*12.0 : duration*12.0*24;
             default:
                  return durationType==DurationType.HOURS ? duration*20.0 : duration*20.0*24;
         }

    }
}
