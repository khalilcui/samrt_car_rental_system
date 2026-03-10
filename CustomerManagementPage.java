package CarRentalSystem;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.effect.DropShadow;

import java.util.List;
import java.util.stream.Collectors;

public class CustomerManagementPage {

    public void showPage() {
        Stage stage = new Stage();
        stage.setTitle("Customer Management");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setVgap(10);
        grid.setHgap(10);
        grid.setStyle("-fx-background-color: #0B3D91;");

        // Labels
        Label idLabel = new Label("Customer ID:");
        Label nameLabel = new Label("Name:");
        idLabel.setTextFill(Color.LIGHTPINK);
        nameLabel.setTextFill(Color.LIGHTPINK);

        TextField idField = new TextField();
        TextField nameField = new TextField();

        // Glow Effect
        DropShadow glow = new DropShadow();
        glow.setColor(Color.PINK);
        glow.setOffsetX(0f);
        glow.setOffsetY(0f);
        glow.setWidth(30);
        glow.setHeight(30);

        idField.setEffect(glow);
        nameField.setEffect(glow);

        // Buttons
        Button addBtn = new Button("Add Customer");
        addBtn.setStyle("-fx-background-color: #FF1493; -fx-text-fill: white; -fx-font-weight: bold;");
        addBtn.setEffect(glow);

        Button viewRentedBtn = new Button("View Rented Customers");
        viewRentedBtn.setStyle("-fx-background-color: #0000FF; -fx-text-fill: white; -fx-font-weight: bold;");

        Button deleteCustomerBtn = new Button("Delete Customer by ID");
        deleteCustomerBtn.setStyle("-fx-background-color: #FF0000; -fx-text-fill: white; -fx-font-weight: bold;");

        // Display Area
        TextArea displayArea = new TextArea();
        displayArea.setEditable(false);
        displayArea.setStyle("-fx-control-inner-background: #001F3F; -fx-text-fill: lightpink;");

        // Add Customer
        addBtn.setOnAction(e -> {
            try {
                String id = idField.getText().toUpperCase();
                String name = nameField.getText();

                if (id.isEmpty() || name.isEmpty()) {
                    displayArea.setText("Error: Please fill both ID and Name fields.");
                    return;
                }

                Customer c = new Customer(id, name);
                CustomerService.addCustomer(c);

                idField.clear();
                nameField.clear();

                displayCustomers(displayArea);

            } catch (Exception ex) {
                displayArea.setText("An unexpected error occurred while adding the customer: " + ex.getMessage());
            }
        });

        // View Rented
        viewRentedBtn.setOnAction(e -> displayRentedCustomers(displayArea));

        // Delete Customer
        deleteCustomerBtn.setOnAction(e -> {
            try {
                String idToDelete = idField.getText().toUpperCase();

                if (idToDelete.isEmpty()) {
                    displayArea.setText("Error: Please enter the Customer ID to delete.");
                    return;
                }

                if (CustomerService.removeCustomer(idToDelete)) {
                    displayArea.setText("Customer with ID " + idToDelete + " deleted successfully.");
                    idField.clear();
                    displayCustomers(displayArea);
                } else {
                    displayArea.setText("Error: Customer with ID " + idToDelete + " not found.");
                }

            } catch (Exception ex) {
                displayArea.setText("An error occurred during deletion: " + ex.getMessage());
            }
        });

        // ⭐ ALL BUTTONS IN ONE HORIZONTAL LINE ⭐
        HBox buttonRow = new HBox(15, addBtn, viewRentedBtn, deleteCustomerBtn);
        buttonRow.setPadding(new Insets(10));
        buttonRow.setStyle("-fx-alignment: center;");

        // Add Controls to Grid
        grid.add(idLabel, 0, 0);
        grid.add(idField, 1, 0);
        grid.add(nameLabel, 0, 1);
        grid.add(nameField, 1, 1);
        grid.add(buttonRow, 0, 2, 2, 1); // ⭐ One line buttons
        grid.add(displayArea, 0, 3, 2, 1);

        // Initial Display
        displayCustomers(displayArea);

        Scene scene = new Scene(grid, 600, 500);
        stage.setScene(scene);
        stage.show();
    }

    private void displayCustomers(TextArea area) {
        StringBuilder sb = new StringBuilder();
        sb.append("--- All Customers ---\n");

        List<Customer> customers = CustomerService.getAllCustomers();

        for (Customer c : customers) {
            sb.append("ID: ").append(c.getId())
              .append(", Name: ").append(c.getName())
              .append("\n");
        }

        area.setText(sb.toString());
    }

    private void displayRentedCustomers(TextArea area) {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Cars Currently Rented Out ---\n");

        List<Car> rentedCars = CarService.getAllCars().stream()
                                         .filter(car -> !car.isAvailable())
                                         .collect(Collectors.toList());

        if (rentedCars.isEmpty()) {
            sb.append("No cars are currently rented out.");
        } else {
            for (Car c : rentedCars) {
                sb.append(String.format("Car ID: %s | %s %s\n",
                        c.getId(), c.getBrand(), c.getModel()));
            }
        }

        area.setText(sb.toString());
    }
}