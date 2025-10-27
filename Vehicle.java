public abstract class Vehicle {
    private String id;
    private String name;
    private int capacity;

    public Vehicle(String id, String name, int capacity) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getCapacity() { return capacity; }

    public abstract String getType();

    // Polymorphic fare calculation
    public abstract double calculateFare(double distance);
}
