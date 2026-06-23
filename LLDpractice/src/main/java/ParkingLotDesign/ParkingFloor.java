package ParkingLotDesign;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private String floorID;
    private List<ParkingSpot> spots;

    public ParkingFloor(String floorID, List<ParkingSpot> spots) {
        this.floorID = floorID;
        this.spots = new ArrayList<>();
    }

    public String getFloorID() {
        return floorID;
    }

    public List<ParkingSpot> getSpots() {
        return spots;
    }

    public void addSpot(ParkingSpot spot){
        spots.add(spot);
    }

    public ParkingSpot findAvailableSpot(Vehicle vehicle){
        for(ParkingSpot spot : spots){
            if(spot.isFree() && spot.canFitVehicle(vehicle)){
                return spot;
            }
        }
        return null;
    }
}
