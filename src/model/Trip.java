package model;

public class Trip {

    public int    tripId;
    public String source;
    public String destination;
    public String status;

    public Trip(int tripId, String source, String destination, String status) {
        this.tripId      = tripId;
        this.source      = source;
        this.destination = destination;
        this.status      = status;
    }

    public String toString() {
        return "Trip[ID=" + tripId + "] " + source + " -> " + destination + " (" + status + ")";
    }
}
