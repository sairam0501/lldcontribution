public class CarParkingSlot extends ParkingSlot {

        public CarParkingSlot(int slotNumber,String spotType){
              super(slotNumber,spotType);
        }

        public boolean canParkVehicle(Vehicle vehicle){
               return "Car".equalsIgnoreCase(vehicle.getVehicleType());
        }


}
