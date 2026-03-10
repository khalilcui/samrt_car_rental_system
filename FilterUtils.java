package CarRentalSystem;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class FilterUtils {

    // Filter rentals by customer ID
    public static List<Rental> filterRentalsByCustomer(List<Rental> rentals, String customerId) {
        return rentals.stream()
                .filter(r -> r.getCustomer().getId().equals(customerId))
                .collect(Collectors.toList());
    }

    // Filter rentals by date range
    public static List<Rental> filterRentalsByDate(List<Rental> rentals, LocalDate startDate, LocalDate endDate) {
        return rentals.stream()
                .filter(r -> !r.getRentDate().isBefore(startDate) && !r.getReturnDate().isAfter(endDate))
                .collect(Collectors.toList());
    }
}
