
public class PremiumParkingFees {

    public double calculateParkingFees(String vechicleType,DurationType durationType,int duration){
        switch (vechicleType.toLowerCase()){
            case "car":
                return durationType==DurationType.HOURS ? duration*25.0 : duration*25.0*24;
            case "bike":
                return durationType==DurationType.HOURS ? duration*18.0 : duration*18.0*24;
            case "auto":
                return durationType==DurationType.HOURS ? duration*22.0 : duration*22.0*24;
            default:
                return durationType==DurationType.HOURS ? duration*30.0 : duration*30.0*24;
        }

    }
}
