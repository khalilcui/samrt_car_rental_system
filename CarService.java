package CarRentalSystem;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CarService {

    private static List<Car> cars = new ArrayList<>();

    static {
        loadCarsFromFile();
        if (cars.isEmpty()) {
            cars.add(new Car("C001", "Honda", "Civic", 50.0, true));
            cars.add(new Car("C002", "Suzuki", "Swift", 60.0, true));
            cars.add(new Car("C003", "Toyota", "Corolla", 70.0, true));
        }
    }

    public static void addCar(Car car) {
        cars.add(car);
        saveCarsToFile();
    }

    public static List<Car> getAllCars() { return cars; }

    public static Car findCarById(String id) {
        return cars.stream().filter(c -> c.getId().equalsIgnoreCase(id)).findFirst().orElse(null);
    }

    public static void updateCar(Car updatedCar) {
        Car car = findCarById(updatedCar.getId());
        if (car != null) {
            car.setAvailable(updatedCar.isAvailable());
            saveCarsToFile();
        }
    }

    public static boolean removeCar(String id) {
        Optional<Car> car = cars.stream().filter(c -> c.getId().equalsIgnoreCase(id)).findFirst();
        if (car.isPresent()) {
            cars.remove(car.get());
            saveCarsToFile();
            return true;
        }
        return false;
    }

    public static void saveCarsToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("cars.txt"))) {
            for (Car c : cars) {
                bw.write(c.getId() + "," + c.getBrand() + "," + c.getModel() + "," + c.getRentPerDay() + "," + c.isAvailable());
                bw.newLine();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static void loadCarsFromFile() {
        File file = new File("cars.txt");
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            cars.clear();
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                cars.add(new Car(parts[0], parts[1], parts[2], Double.parseDouble(parts[3]), Boolean.parseBoolean(parts[4])));
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
}