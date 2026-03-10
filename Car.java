package CarRentalSystem;

public class Car {

    private String id;
    private String brand;
    private String model;
    private double rentPerDay;
    private boolean available;

    public Car(String id, String brand, String model, double rentPerDay, boolean available) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.available = available;
    }

    public String getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getRentPerDay() { return rentPerDay; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}