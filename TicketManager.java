import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;

public class TicketManager {
    // aggregation: manages bookings but bookings could exist independently
    private List<Booking> bookings = new ArrayList<>();
    private DataStore store = new DataStore();

    public void seedSampleData() {
        store.addVehicle(new Train("T1", "Argo Parahyangan", 200));
        store.addRoute(new Route("R1", "Bandung", "Jakarta", 150));
        store.addRoute(new Route("R2", "Surabaya", "Malang", 90));
    }

    public void run() {
        boolean exit = false;
        while (!exit) {
            try {
                InputHelper.printMainMenu();
                int choice = InputHelper.nextInt("Choose: ");
                switch (choice) {
                    case 1: addBooking(); break;
                    case 2: cancelBooking(); break;
                    case 3: listBookings(); break;
                    case 4: listVehicles(); break;
                    case 5: listRoutes(); break;
                    case 0: exit = true; break;
                    default: System.out.println("Unknown choice");
                }
            } catch (InputMismatchException ime) {
                System.out.println("Invalid input. Please try again.");
                InputHelper.clearLine();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Exiting. Goodbye.");
    }

    private void addBooking() {
        System.out.println("-- Add Booking --");
        String pid = InputHelper.nextString("Passenger ID: ");
        String pname = InputHelper.nextString("Passenger name: ");
        Passenger p = new Passenger(pid, pname);

        store.listVehicles();
        String vid = InputHelper.nextString("Vehicle ID to use: ");
        Vehicle v = store.getVehicle(vid);
        if (v == null) { System.out.println("Vehicle not found"); return; }

        store.listRoutes();
        String rid = InputHelper.nextString("Route ID to use: ");
        Route r = store.getRoute(rid);
        if (r == null) { System.out.println("Route not found"); return; }

        String seat = InputHelper.nextString("Seat number: ");
        Booking b = new Booking(p, v, r, seat);
        bookings.add(b);
        System.out.println("Booking created: " + b.getId() + " Price: " + b.getPrice());
    }

    private void cancelBooking() {
        System.out.println("-- Cancel Booking --");
        String id = InputHelper.nextString("Booking ID: ");
        Booking found = null;
        for (Booking b : bookings) if (b.getId().equals(id)) { found = b; break; }
        try {
            if (found == null) throw new NotFoundException("Booking not found: " + id);
            bookings.remove(found);
            System.out.println("Booking canceled: " + id);
        } catch (NotFoundException nfe) {
            System.out.println(nfe.getMessage());
        }
    }

    private void listBookings() {
        if (bookings.isEmpty()) { System.out.println("No bookings."); return; }
        System.out.println("-- Bookings --");
        for (Booking b : bookings) System.out.println(b);
    }

    public void listVehicles() {
        store.listVehicles();
    }

    public void listRoutes() {
        store.listRoutes();
    }
}
