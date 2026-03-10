package CarRentalSystem;

import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;

import java.util.HashMap;

public class GraphUtils {

    public static void populateBarChart(BarChart<String, Number> chart, HashMap<String, Integer> data) {
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Rentals");

        for (String key : data.keySet()) {
            series.getData().add(new XYChart.Data<>(key, data.get(key)));
        }

        chart.getData().add(series);
    }
}
