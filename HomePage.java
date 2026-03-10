package CarRentalSystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import CarRentalSystem.LoyaltyReportPage;
import CarRentalSystem.CarManagementPage; 
import CarRentalSystem.CustomerManagementPage;
import CarRentalSystem.RentalManagementPage;
import CarRentalSystem.ReportsPage;

public class HomePage {

    public void showPage(Stage primaryStage) {
        primaryStage.setTitle("Smart Car Rental System");

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        // Background Image
        try {
            Image bg = new Image(getClass().getResource("/CarRentalSystem/carr.png").toExternalForm());
            BackgroundImage bgImg = new BackgroundImage(
                    bg,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER,
                    new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true)
            );
            root.setBackground(new Background(bgImg));
        } catch (Exception e) {
            root.setStyle("-fx-background-color: #001f3f;");
        }

        // TITLE
        Text title = new Text("SMART CAR RENTAL SYSTEM");
        title.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 36));
        title.setFill(Color.CYAN);
        title.setStyle("-fx-effect: dropshadow(gaussian, #0088aa, 12, 0.35, 0, 0);");
        BorderPane.setAlignment(title, Pos.TOP_CENTER);
        root.setTop(title);

        // ------------------ BUTTONS ------------------
        VBox buttons = new VBox(20);
        buttons.setAlignment(Pos.CENTER); // 🔥 Full Center
        buttons.setPadding(new Insets(10));

        String btnStyle =
                "-fx-background-color: rgba(0,0,0,0.25);" +
                "-fx-text-fill: #00eaff;" +
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 12;" +
                "-fx-border-radius: 12;" +
                "-fx-border-color: rgba(0,255,255,0.6);" +
                "-fx-border-width: 2;" +
                "-fx-effect: dropshadow(gaussian, #00eaff, 15, 0.3, 0, 0);";

        Button carBtn = new Button("Car Management");
        Button customerBtn = new Button("Customer Management");
        Button rentalBtn = new Button("Rental Management");
        Button reportBtn = new Button("Reports");
        Button loyaltyBtn = new Button("Customer Loyalty & Insights ⭐");

        carBtn.setStyle(btnStyle);
        customerBtn.setStyle(btnStyle);
        rentalBtn.setStyle(btnStyle);
        reportBtn.setStyle(btnStyle);
        loyaltyBtn.setStyle(btnStyle);

        carBtn.setPrefWidth(250);
        customerBtn.setPrefWidth(250);
        rentalBtn.setPrefWidth(250);
        reportBtn.setPrefWidth(250);
        loyaltyBtn.setPrefWidth(250);

        // BUTTON ACTIONS
        carBtn.setOnAction(e -> new CarManagementPage().showPage());
        customerBtn.setOnAction(e -> new CustomerManagementPage().showPage());
        rentalBtn.setOnAction(e -> new RentalManagementPage().showPage());
        reportBtn.setOnAction(e -> new ReportsPage().showPage());
        loyaltyBtn.setOnAction(e -> new LoyaltyReportPage().showPage());

        buttons.getChildren().addAll(carBtn, customerBtn, rentalBtn, reportBtn, loyaltyBtn);

        root.setCenter(buttons); // 🔥 Center of screen

        // ------------------ SCENE ------------------
        Scene scene = new Scene(root, 900, 600);
        primaryStage.setScene(scene);
        primaryStage.setMaximized(true);
        primaryStage.setFullScreen(true);
        primaryStage.show();
    }
}
