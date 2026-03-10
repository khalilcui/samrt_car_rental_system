package CarRentalSystem;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SettingsPage {

    public void showPage() {
        Stage stage = new Stage();
        stage.setTitle("Settings");

        VBox root = new VBox(20);
        root.setPadding(new Insets(20));

        Button pinkThemeBtn = new Button("Pink Theme");
        Button defaultThemeBtn = new Button("Default Theme");

        pinkThemeBtn.setOnAction(e -> root.setStyle("-fx-background-color: #FFC0CB;"));
        defaultThemeBtn.setOnAction(e -> root.setStyle("-fx-background-color: #FFFFFF;"));

        root.getChildren().addAll(pinkThemeBtn, defaultThemeBtn);

        Scene scene = new Scene(root, 400, 200);
        stage.setScene(scene);
        stage.show();
    }
}
