package CarRentalSystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class RentalManagementPage {

    public void showPage() {
        Stage stage = new Stage();
        stage.setTitle("Car Rent / Return Management");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setVgap(10);
        grid.setHgap(10);
        grid.setAlignment(Pos.TOP_LEFT);
        grid.setStyle("-fx-background-color: #0B3D91;"); // Dark Blue Background

        // --- RENT A CAR SECTION ---
        Label rentTitle = new Label("RENT A CAR");
        rentTitle.setTextFill(Color.LIGHTPINK);
        rentTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 18px;");

        Label carIdLabel = new Label("Car ID:");
        carIdLabel.setTextFill(Color.LIGHTPINK);
        TextField carIdField = new TextField();

        Label customerIdLabel = new Label("Customer ID:");
        customerIdLabel.setTextFill(Color.LIGHTPINK);
        TextField customerIdField = new TextField();

        Label daysLabel = new Label("Days to Rent:");
        daysLabel.setTextFill(Color.LIGHTPINK);
        TextField daysField = new TextField();

        Button rentBtn = new Button("Rent Car");
        rentBtn.setStyle("-fx-background-color: #FF1493; -fx-text-fill: white; -fx-font-weight: bold;");

        // --- RETURN CAR SECTION ---
        Label returnTitle = new Label("RETURN CAR");
        returnTitle.setTextFill(Color.LIGHTBLUE);
        returnTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 18px;");

        Label returnCarIdLabel = new Label("Car ID to Return:");
        returnCarIdLabel.setTextFill(Color.LIGHTPINK);
        TextField returnCarIdField = new TextField();

        Button returnBtn = new Button("Return Car");
        returnBtn.setStyle("-fx-background-color: #FF7F50; -fx-text-fill: white; -fx-font-weight: bold;");

        // --- DISPLAY AREA ---
        TextArea displayArea = new TextArea();
        displayArea.setEditable(false);
        displayArea.setStyle("-fx-control-inner-background: #001F3F; -fx-text-fill: lightpink;");
        displayArea.setPrefHeight(150);

        // --- RENT ACTION ---
        rentBtn.setOnAction(e -> {
            try {
                String carId = carIdField.getText().toUpperCase();
                String customerId = customerIdField.getText().toUpperCase();

                int days;
                try {
                    days = Integer.parseInt(daysField.getText());
                    if (days <= 0) {
                        displayArea.setText("Error: Days to Rent must be a positive number.");
                        return;
                    }
                } catch (NumberFormatException ex) {
                    displayArea.setText("Error: Days to Rent must be a valid number.");
                    return;
                }

                Car car = CarService.findCarById(carId);
                Customer customer = CustomerService.findCustomerById(customerId);

                if (car == null) { displayArea.setText("Error: Car ID not found."); return; }
                if (customer == null) { displayArea.setText("Error: Customer ID not found."); return; }
                if (!car.isAvailable()) { displayArea.setText("Error: Car is already rented."); return; }

                LocalDate rentDate = LocalDate.now();
                LocalDate returnDateEstimate = rentDate.plusDays(days);
                double totalRent = car.getRentPerDay() * days;

                // Update Car availability
                car.setAvailable(false);
                CarService.updateCar(car);

                // Start rental
                Rental rental = new Rental(car, customer, rentDate, totalRent);
                RentalService.addRental(rental); // ✅ Updated method

                displayArea.setText(String.format(
                        "Success! Car %s rented by %s.\nExpected Return: %s\nEstimated Rent: %.2f",
                        carId, customer.getName(), returnDateEstimate.toString(), totalRent
                ));

                carIdField.clear();
                customerIdField.clear();
                daysField.clear();

            } catch (Exception ex) {
                displayArea.setText("Error during rental: " + ex.getMessage());
            }
        });

        // --- RETURN ACTION ---
        returnBtn.setOnAction(e -> {
            String carId = returnCarIdField.getText().toUpperCase();
            Car car = CarService.findCarById(carId);

            if (car == null) { displayArea.setText("Error: Car ID not found."); return; }
            if (car.isAvailable()) { displayArea.setText("Error: Car is already available."); return; }

            Rental rental = RentalService.findActiveRentalByCarId(carId);
            if (rental == null) { displayArea.setText("Error: Active rental record not found for Car ID " + carId); return; }

            car.setAvailable(true);
            CarService.updateCar(car);

            LocalDate actualReturnDate = LocalDate.now();
            long daysRented = ChronoUnit.DAYS.between(rental.getRentDate(), actualReturnDate);
            daysRented = Math.max(1, daysRented);
            double finalCost = car.getRentPerDay() * daysRented;

            // Complete rental
            rental.setReturnDate(actualReturnDate);
            rental.setTotalRent(finalCost);
            RentalService.completeRental(rental); // ✅ Updated method

            displayArea.setText(String.format(
                    "Car %s returned successfully by %s.\nTotal days rented: %d\nFinal Cost: %.2f",
                    carId, rental.getCustomer().getName(), daysRented, finalCost
            ));
            returnCarIdField.clear();
        });

        // --- LAYOUT ---
        grid.add(rentTitle, 0, 0, 2, 1);
        grid.add(carIdLabel, 0, 1); grid.add(carIdField, 1, 1);
        grid.add(customerIdLabel, 0, 2); grid.add(customerIdField, 1, 2);
        grid.add(daysLabel, 0, 3); grid.add(daysField, 1, 3);
        grid.add(rentBtn, 1, 4);

        Separator separator = new Separator();
        separator.setStyle("-fx-border-color: lightblue; -fx-border-width: 1;");
        grid.add(separator, 0, 5, 2, 1);

        grid.add(returnTitle, 0, 6, 2, 1);
        grid.add(returnCarIdLabel, 0, 7); grid.add(returnCarIdField, 1, 7);
        grid.add(returnBtn, 1, 8);

        grid.add(new Label(), 0, 9);
        grid.add(displayArea, 0, 10, 2, 1);

        Scene scene = new Scene(grid, 550, 600);
        stage.setScene(scene);
        stage.show();
    }
}
