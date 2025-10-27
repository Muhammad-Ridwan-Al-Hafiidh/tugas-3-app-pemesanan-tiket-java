public class Train extends Vehicle {
    public Train(String id, String name, int capacity) {
        super(id, name, capacity);
    }

    @Override
    public String getType() { return "Train"; }

    @Override
    public double calculateFare(double distance) {
        // Simple calculation: base 0.5 per km
        return distance * 0.5;
    }
}
