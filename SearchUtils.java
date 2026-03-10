package CarRentalSystem;

import java.util.List;
import java.util.stream.Collectors;

public class SearchUtils {

    // Search cars by brand or model
    public static List<Car> searchCars(List<Car> cars, String keyword) {
        return cars.stream()
                .filter(c -> c.getBrand().toLowerCase().contains(keyword.toLowerCase()) ||
                             c.getModel().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Search customers by name
    public static List<Customer> searchCustomers(List<Customer> customers, String keyword) {
        return customers.stream()
                .filter(c -> c.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}
