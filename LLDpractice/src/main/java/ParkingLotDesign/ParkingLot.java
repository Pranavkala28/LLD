package ParkingLotDesign;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {
    private String name;
    private List<ParkingFloor> floors;
    private Map<String, ParkingSpot> occupiedSpots;
    private Map<String,Ticket> activeTickets;

    public ParkingLot(String name, List<ParkingFloor> floors, Map<String, ParkingSpot> occupiedSpots, Map<String, Ticket> activeTickets) {
        this.name = name;
        this.floors = new ArrayList<>();
        this.occupiedSpots = new HashMap<>();
        this.activeTickets = new HashMap<>();
    }

    public void addFloor(ParkingFloor floor){
        floors.add(floor);
    }

    public Ticket parkVehicle(Vehicle vehicle){
        for(ParkingFloor floor : floors){
            ParkingSpot spot = floor.findAvailableSpot(vehicle);
            if(spot != null && spot.parkVehicle(vehicle)){
                Ticket tkt = new Ticket(vehicle.getLicenseNum(), spot.getSpotID());
                activeTickets.put(tkt.getTicketID(), tkt);
                occupiedSpots.put(tkt.getTicketID(), spot);
            }
        }
        return null;
    }

    public void unPark(String ticketID){
        Ticket tkt = activeTickets.get(ticketID);
        ParkingSpot spot = occupiedSpots.get(ticketID);

        if(tkt == null || spot == null){
            System.out.println("Invalid");
            return;
        }

        spot.removeVehicle();
        activeTickets.remove(ticketID);
        occupiedSpots.remove(ticketID);
    }

    public void displayAvailability(){
        for(ParkingFloor floor : floors){
            System.out.println("Floor: " + floor.getFloorID());
            for(ParkingSpot spot : floor.getSpots()){
                System.out.println("Spot: " + spot.getSpotID()
                        + ", Type: " + spot.getVehicleType()
                        + ", Free: " + spot.isFree());
            }
        }
    }
}
