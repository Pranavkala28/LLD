package ParkingLotDesign;

import java.time.LocalTime;

public class Ticket {
    private String ticketID;
    private String spotID;
    private String licenseNum;
    private LocalTime entryTime;

    public Ticket( String spotID, String licenseNum) {
        this.spotID = spotID;
        this.licenseNum = licenseNum;
        this.entryTime = LocalTime.now();
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketID='" + ticketID + '\'' +
                ", spotID='" + spotID + '\'' +
                ", licenseNum='" + licenseNum + '\'' +
                ", entryTime=" + entryTime +
                '}';
    }

    public String getTicketID() {
        return ticketID;
    }

    public String getSpotID() {
        return spotID;
    }

    public String getLicenseNum() {
        return licenseNum;
    }

    public LocalTime getEntryTime() {
        return entryTime;
    }
}
