package CarRentalSystem;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LoyaltyReportPage {
    public void showPage() {
        Stage stage = new Stage();
        stage.setTitle("Customer Loyalty & Insights");
        
        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #3f004d;"); // Purple Background

        Label title = new Label("Customer Loyalty Program & Top Renters");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setTextFill(Color.LAVENDER);

        TextArea reportArea = new TextArea();
        reportArea.setEditable(false);
        reportArea.setPrefHeight(200);
        reportArea.setStyle("-fx-control-inner-background: #1a0033; -fx-text-fill: #ff99ff;");

        PieChart customerPieChart = new PieChart();
        customerPieChart.setTitle("Top 5 Customers by Rental Count");
        customerPieChart.setStyle("-fx-background-color: #1a0033;");
        
        // 🚀 Generating the report
        String report = generateLoyaltyReport(customerPieChart);
        reportArea.setText(report);
        
        root.getChildren().addAll(title, reportArea, customerPieChart);
        
        Scene scene = new Scene(root, 700, 650);
        stage.setScene(scene);
        stage.show();
    }
    
    // Method to generate the report data and update the PieChart
    private String generateLoyaltyReport(PieChart pieChart) {
        StringBuilder sb = new StringBuilder();
        List<Rental> allRentals = RentalService.getAllRentals();
        
        // ✅ FIX: Filter out null customers to prevent NullPointerException
        Map<Customer, Long> rentalCountByCustomer = allRentals.stream()
            .filter(r -> r.getCustomer() != null) // Avoids NPE at getCustomer()
            .collect(Collectors.groupingBy(
                Rental::getCustomer, 
                Collectors.counting()
            ));
            
        // Find Top 5 Customers
        List<Map.Entry<Customer, Long>> topCustomers = rentalCountByCustomer.entrySet().stream()
            .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
            .limit(5)
            .collect(Collectors.toList());

        sb.append("--- Customer Loyalty Report ---\n\n");
        sb.append(String.format("Total Rentals Recorded: %d\n", allRentals.size()));
        sb.append(String.format("Total Unique Renting Customers: %d\n\n", rentalCountByCustomer.size()));
        
        sb.append("--- Top 5 Customers (By Rental Count) ---\n");
        if (topCustomers.isEmpty()) {
            sb.append("No completed rentals data available.\n");
            pieChart.setData(FXCollections.emptyObservableList());
        } else {
            pieChart.setData(FXCollections.observableArrayList(
                topCustomers.stream()
                    .map(entry -> new PieChart.Data(entry.getKey().getName(), entry.getValue()))
                    .collect(Collectors.toList())
            ));
            
            for (int i = 0; i < topCustomers.size(); i++) {
                Map.Entry<Customer, Long> entry = topCustomers.get(i);
                sb.append(String.format("%d. %s (ID: %s) - %d Rentals\n", 
                    i + 1, entry.getKey().getName(), entry.getKey().getId(), entry.getValue()));
            }
        }
        
        return sb.toString();
    }
}