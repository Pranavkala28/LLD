package ParkingLotDesign;

public abstract class ParkingSpot {
    private String spotID;
    private VehicleType vehicleType;

    private Vehicle parkedVehicle;

    public ParkingSpot(String spotID, VehicleType vehicleType) {
        this.spotID = spotID;
        this.vehicleType = vehicleType;
    }

    public String getSpotID() {
        return spotID;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public boolean isFree(){
        return parkedVehicle == null;
    }

    public boolean canFitVehicle(Vehicle vehicle){
        return isFree() && vehicle.getVehicleType() == vehicleType;
    }

    public boolean parkVehicle(Vehicle vehicle){
        if(!canFitVehicle(vehicle)){
            return false;
        }

        parkedVehicle = vehicle;
        return true;

    }

    public void removeVehicle(){
        parkedVehicle = null;
    }

}
