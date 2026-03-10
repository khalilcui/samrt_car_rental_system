package CarRentalSystem;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerService {

    private static List<Customer> customers = new ArrayList<>();

    static {
        loadCustomersFromFile();
        if (customers.isEmpty()) {
            customers.add(new Customer("U001", "Ali Khan", "03001234567", "ali@example.com"));
            customers.add(new Customer("U002", "Sara Ahmed", "03217654321", "sara@example.com"));
        }
    }

    public static void addCustomer(Customer customer) {
        customers.add(customer);
        saveCustomersToFile();
    }

    public static List<Customer> getAllCustomers() { return customers; }

    public static Customer findCustomerById(String id) {
        return customers.stream().filter(c -> c.getId().equalsIgnoreCase(id)).findFirst().orElse(null);
    }

    public static void updateCustomer(Customer updatedCustomer) {
        Customer customer = findCustomerById(updatedCustomer.getId());
        if (customer != null) {
            customer.setName(updatedCustomer.getName());
            customer.setPhone(updatedCustomer.getPhone());
            customer.setEmail(updatedCustomer.getEmail());
            saveCustomersToFile();
        }
    }

    public static boolean removeCustomer(String id) {
        Optional<Customer> customer = customers.stream().filter(c -> c.getId().equalsIgnoreCase(id)).findFirst();
        if (customer.isPresent()) {
            customers.remove(customer.get());
            saveCustomersToFile();
            return true;
        }
        return false;
    }

    public static void saveCustomersToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("customers.txt"))) {
            for (Customer c : customers) {
                bw.write(c.getId() + "," + c.getName() + "," + c.getPhone() + "," + c.getEmail());
                bw.newLine();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static void loadCustomersFromFile() {
        File file = new File("customers.txt");
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            customers.clear();
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                customers.add(new Customer(parts[0], parts[1], parts[2], parts[3]));
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
}