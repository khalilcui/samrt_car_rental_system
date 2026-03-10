package CarRentalSystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class ReportsPage {

    public void showPage() {
        Stage stage = new Stage();
        stage.setTitle("System Reports and Analytics");

        TabPane tabPane = new TabPane();
        tabPane.setStyle("-fx-background-color: #001f3f;");

        // ------------------ TAB 1: Monthly Rental Graph ------------------
        Tab monthlyRentalsTab = new Tab("Monthly Rentals");
        monthlyRentalsTab.setClosable(false);
        VBox monthlyVBox = new VBox(20);
        monthlyVBox.setAlignment(Pos.CENTER);
        monthlyVBox.setPadding(new Insets(20));
        monthlyVBox.setStyle("-fx-background-color: #001f3f;");

        Label title = new Label("Rental Activity - Last 12 Months");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        title.setTextFill(Color.CYAN);

        // Define the Axes
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel("Month (Year)");
        yAxis.setLabel("Number of Rentals");

        // Create the Bar Chart
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Monthly Rental Count");
        barChart.setLegendVisible(false);
        
        // 🚀 LOGIC FOR GRAPH DATA
        HashMap<String, Integer> monthlyData = getMonthlyRentalCount(RentalService.getAllRentals());
        
        // Populate the chart using GraphUtils
        GraphUtils.populateBarChart(barChart, monthlyData);
        
        monthlyVBox.getChildren().addAll(title, barChart);
        monthlyRentalsTab.setContent(monthlyVBox);
        tabPane.getTabs().add(monthlyRentalsTab);

        // ------------------ TAB 2: Other Reports ------------------
        Tab summaryTab = new Tab("Summary");
        summaryTab.setClosable(false);
        // ... (You can add more reports here later) ...
        Label summaryLabel = new Label("Detailed summary reports go here.");
        summaryLabel.setTextFill(Color.LIGHTBLUE);
        VBox summaryVBox = new VBox(summaryLabel);
        summaryVBox.setPadding(new Insets(20));
        summaryVBox.setStyle("-fx-background-color: #001f3f;");
        summaryTab.setContent(summaryVBox);
        tabPane.getTabs().add(summaryTab);

        Scene scene = new Scene(tabPane, 700, 500);
        stage.setScene(scene);
        stage.show();
    }
    
    // Helper function to process data for the graph
    private HashMap<String, Integer> getMonthlyRentalCount(List<Rental> rentals) {
        HashMap<String, Integer> data = new HashMap<>();
        
        rentals.stream()
               .filter(r -> r.getRentDate() != null)
               .collect(Collectors.groupingBy(
                   r -> r.getRentDate().getMonth().toString().substring(0, 3) + " " + r.getRentDate().getYear(),
                   Collectors.summingInt(r -> 1)
               )).forEach((key, value) -> data.put(key, value));

        return data;
    }
}