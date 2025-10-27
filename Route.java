public class Route {
    private String id;
    private String origin;
    private String destination;
    private double distanceKm;

    public Route(String id, String origin, String destination, double distanceKm) {
        this.id = id;
        this.origin = origin;
        this.destination = destination;
        this.distanceKm = distanceKm;
    }

    public String getId() { return id; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public double getDistanceKm() { return distanceKm; }

    @Override
    public String toString() {
        return id + ": " + origin + " -> " + destination + " (" + distanceKm + " km)";
    }
}
