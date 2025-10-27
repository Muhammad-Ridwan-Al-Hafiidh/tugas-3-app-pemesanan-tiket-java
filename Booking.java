import java.util.UUID;

public class Booking {
    private String id;
    private Passenger passenger; // association
    private Vehicle vehicle; // association
    private Route route; // association
    private Seat seat; // composition: created and owned by Booking
    private double price;
    private TicketReceipt receipt; // composition: receipt created by Booking

    public Booking(Passenger passenger, Vehicle vehicle, Route route, String seatNumber) {
        this.id = UUID.randomUUID().toString();
        this.passenger = passenger;
        this.vehicle = vehicle;
        this.route = route;
        this.seat = new Seat(seatNumber); // composition
        this.price = vehicle.calculateFare(route.getDistanceKm());
        this.receipt = new TicketReceipt(UUID.randomUUID().toString(), this.id, this.price);
    }

    public String getId() { return id; }
    public Passenger getPassenger() { return passenger; }
    public Vehicle getVehicle() { return vehicle; }
    public Route getRoute() { return route; }
    public Seat getSeat() { return seat; }
    public double getPrice() { return price; }
    public TicketReceipt getReceipt() { return receipt; }

    @Override
    public String toString() {
        return String.format("Booking[%s] %s | %s | %s | seat=%s | price=%.2f | %s",
                id, passenger, vehicle.getName(), route, seat, price, receipt.getReceiptId());
    }
}
