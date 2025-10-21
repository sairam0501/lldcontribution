public class BikeParkingSlot extends ParkingSlot{


    public BikeParkingSlot(int slotNumber,String spotType){
        super(slotNumber,spotType);
    }

     @Override
    public boolean canParkVehicle(Vehicle vehicle){
        return "Bike".equalsIgnoreCase(vehicle.getVehicleType());
    }

}
