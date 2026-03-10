package CarRentalSystem;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RentalService {

    private static List<Rental> rentals = new ArrayList<>();

    static {
        loadRentalsFromFile();
    }

    public static void addRental(Rental rental) {
        rentals.add(rental);
        saveRentalsToFile();
    }

    public static List<Rental> getAllRentals() { return rentals; }

    public static Rental findActiveRentalByCarId(String carId) {
        return rentals.stream()
                .filter(r -> r.getCar() != null && r.getCar().getId().equalsIgnoreCase(carId) && r.getReturnDate() == null)
                .findFirst().orElse(null);
    }

    public static void completeRental(Rental rental) {
        // Already updated rental with returnDate & totalRent
        saveRentalsToFile();
    }

    public static void saveRentalsToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("rentals.txt"))) {
            for (Rental r : rentals) {
                bw.write(r.getRentalId() + "," +
                         r.getCar().getId() + "," +
                         r.getCustomer().getId() + "," +
                         r.getRentDate() + "," +
                         (r.getReturnDate() != null ? r.getReturnDate() : "") + "," +
                         r.getTotalRent());
                bw.newLine();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static void loadRentalsFromFile() {
        File file = new File("rentals.txt");
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            rentals.clear();
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                Car car = CarService.findCarById(parts[1]);
                Customer customer = CustomerService.findCustomerById(parts[2]);
                LocalDate rentDate = LocalDate.parse(parts[3]);
                LocalDate returnDate = parts[4].isEmpty() ? null : LocalDate.parse(parts[4]);
                double totalRent = Double.parseDouble(parts[5]);
                rentals.add(new Rental(parts[0], car, customer, rentDate, returnDate, totalRent));
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
}
