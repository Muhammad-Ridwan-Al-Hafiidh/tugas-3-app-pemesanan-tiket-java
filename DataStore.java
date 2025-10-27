import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataStore {
    // aggregation: store holds references but doesn't strictly own external objects
    private Map<String, Vehicle> vehicles = new HashMap<>();
    private Map<String, Route> routes = new HashMap<>();

    public void addVehicle(Vehicle v) { vehicles.put(v.getId(), v); }
    public Vehicle getVehicle(String id) { return vehicles.get(id); }
    public void listVehicles() {
        System.out.println("-- Vehicles --");
        for (Vehicle v : vehicles.values()) {
            System.out.println(v.getId() + " | " + v.getName() + " | " + v.getType() + " | cap=" + v.getCapacity());
        }
    }

    public void addRoute(Route r) { routes.put(r.getId(), r); }
    public Route getRoute(String id) { return routes.get(id); }
    public void listRoutes() {
        System.out.println("-- Routes --");
        for (Route r : routes.values()) System.out.println(r);
    }

    public List<Route> getAllRoutes() { return new ArrayList<>(routes.values()); }
}
