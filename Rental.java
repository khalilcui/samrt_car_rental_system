package CarRentalSystem;

import java.time.LocalDate;

public class Rental {
    private String rentalId;
    private Car car;
    private Customer customer;
    private LocalDate rentDate;
    private LocalDate returnDate;
    private double totalRent;

    public Rental(String rentalId, Car car, Customer customer, LocalDate rentDate, LocalDate returnDate, double totalRent) {
        this.rentalId = rentalId;
        this.car = car;
        this.customer = customer;
        this.rentDate = rentDate;
        this.returnDate = returnDate;
        this.totalRent = totalRent;
    }

    public Rental(Car car, Customer customer, LocalDate rentDate, double totalRent) {
        this(String.valueOf(System.currentTimeMillis()), car, customer, rentDate, null, totalRent);
    }

    public String getRentalId() { return rentalId; }
    public Car getCar() { return car; }
    public Customer getCustomer() { return customer; }
    public LocalDate getRentDate() { return rentDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public double getTotalRent() { return totalRent; }

    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public void setTotalRent(double totalRent) { this.totalRent = totalRent; }
}
