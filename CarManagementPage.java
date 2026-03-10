package CarRentalSystem;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox; // HBox import kiya gaya
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.List;
import java.util.stream.Collectors;

public class CarManagementPage {
    
    // local list remove kar di gayi hai, hum CarService use kar rahe hain

    public void showPage() {
        Stage stage = new Stage();
        stage.setTitle("Car Management");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setVgap(10);
        grid.setHgap(10);
        grid.setStyle("-fx-background-color: #0B3D91;"); // Dark blue

        // 1. Controls ko declare karen
        Label idLabel = new Label("Car ID:");
        idLabel.setTextFill(Color.LIGHTBLUE);
        TextField idField = new TextField();

        Label brandLabel = new Label("Brand:");
        brandLabel.setTextFill(Color.LIGHTBLUE);
        TextField brandField = new TextField();

        Label modelLabel = new Label("Model:");
        modelLabel.setTextFill(Color.LIGHTBLUE);
        TextField modelField = new TextField();

        Label rentLabel = new Label("Rent per Day:");
        rentLabel.setTextFill(Color.LIGHTBLUE);
        TextField rentField = new TextField();

        // Buttons
        Button addBtn = new Button("Add Car");
        addBtn.setStyle("-fx-background-color: #FF1493; -fx-text-fill: white; -fx-font-weight: bold;");

        // ✅ New Buttons
        Button viewAvailableBtn = new Button("View Available Cars");
        viewAvailableBtn.setStyle("-fx-background-color: #008000; -fx-text-fill: white; -fx-font-weight: bold;"); // Green
        
        Button deleteCarBtn = new Button("Delete Car by ID");
        deleteCarBtn.setStyle("-fx-background-color: #FF0000; -fx-text-fill: white; -fx-font-weight: bold;"); // Red

        TextArea displayArea = new TextArea();
        displayArea.setEditable(false);
        displayArea.setStyle("-fx-control-inner-background: #001F3F; -fx-text-fill: lightblue;");

        // 2. Button Action (Logic)
        addBtn.setOnAction(e -> {
            try {
                String id = idField.getText().toUpperCase();
                String brand = brandField.getText();
                String model = modelField.getText();
                
                if (id.isEmpty() || brand.isEmpty() || model.isEmpty() || rentField.getText().isEmpty()) {
                    displayArea.setText("Error: Please fill all fields.");
                    return;
                }
                
                double rent = Double.parseDouble(rentField.getText());
                

                Car car = new Car(id, brand, model, rent, true);
                
                CarService.addCar(car); 
                
                // Clear fields
                idField.clear();
                brandField.clear();
                modelField.clear();
                rentField.clear();
                
                displayCars(displayArea);
            } catch (NumberFormatException ex) {
                displayArea.setText("Error: Rent per Day must be a valid number.");
            } catch (Exception ex) {
                 displayArea.setText("An unexpected error occurred while adding the car: " + ex.getMessage());
            }
        });

        // ✅ View Available Cars Action
        viewAvailableBtn.setOnAction(e -> {
            displayAvailableCars(displayArea);
        });

        // ✅ Delete Car Action
        deleteCarBtn.setOnAction(e -> {
            try {
                String idToDelete = idField.getText().toUpperCase();
                if (idToDelete.isEmpty()) {
                    displayArea.setText("Error: Please enter the Car ID to delete in the ID field.");
                    return;
                }

                if (CarService.removeCar(idToDelete)) {
                    displayArea.setText("Car with ID " + idToDelete + " deleted successfully.");
                    idField.clear();
                    displayCars(displayArea); // Refresh the list
                } else {
                    displayArea.setText("Error: Car with ID " + idToDelete + " not found.");
                }
            } catch (Exception ex) {
                displayArea.setText("An error occurred during car deletion: " + ex.getMessage());
            }
        });


        // 3. Grid mein controls aur buttons ko add karen
        grid.add(idLabel, 0, 0); 
        grid.add(idField, 1, 0);
        grid.add(brandLabel, 0, 1); 
        grid.add(brandField, 1, 1);
        grid.add(modelLabel, 0, 2); 
        grid.add(modelField, 1, 2);
        grid.add(rentLabel, 0, 3); 
        grid.add(rentField, 1, 3);
        
        // HBox for buttons (Better layout)
        HBox buttonBox = new HBox(10, addBtn, viewAvailableBtn, deleteCarBtn);
        grid.add(buttonBox, 0, 4, 2, 1); // Row 4 mein 2 columns tak faila do

        grid.add(displayArea, 0, 5, 2, 1); // Display Area ko neeche shift kiya gaya
        
        // 4. Initial display
        displayCars(displayArea);

        Scene scene = new Scene(grid, 550, 400); // Scene size adjust kiya gaya
        stage.setScene(scene);
        stage.show();
    }

    private void displayCars(TextArea area) {
        StringBuilder sb = new StringBuilder();
        sb.append("--- All Cars ---\n");
        List<Car> carList = CarService.getAllCars(); 
        for (Car c : carList) {
            sb.append(String.format("ID: %s | %s %s | Rent: %.2f | Status: %s\n",
                    c.getId(), c.getBrand(), c.getModel(), c.getRentPerDay(), 
                    c.isAvailable() ? "Available" : "Rented"));
        }
        area.setText(sb.toString());
    }
    
    // ✅ New Function: Display Available Cars
    private void displayAvailableCars(TextArea area) {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Available Cars ---\n");
        List<Car> availableCars = CarService.getAllCars().stream()
                                     .filter(Car::isAvailable) // Sirf Available cars filter ki
                                     .collect(Collectors.toList());
        
        for (Car c : availableCars) {
            sb.append(String.format("ID: %s | %s %s | Rent: %.2f\n",
                    c.getId(), c.getBrand(), c.getModel(), c.getRentPerDay()));
        }
        area.setText(sb.toString());
    }
}