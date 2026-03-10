package CarRentalSystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class LoginPage {

    public void show() {
        Stage stage = new Stage();
        stage.setTitle("Login - Smart Car Rental System");

        // Root pane
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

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
            System.out.println("Login background not found!");
            root.setStyle("-fx-background-color: #001f3f;");
        }

        // Title
        Label title = new Label("SMART CAR RENTAL SYSTEM");
        title.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 32));
        title.setTextFill(Color.CYAN);
        title.setStyle("-fx-effect: dropshadow(gaussian, #00eaff, 15, 0.3, 0, 0);");

        // Username
        Label userLabel = new Label("Username:");
        userLabel.setTextFill(Color.WHITE);
        TextField username = new TextField();
        username.setPromptText("Enter username");
        username.setMaxWidth(250);

        // Password
        Label passLabel = new Label("Password:");
        passLabel.setTextFill(Color.WHITE);
        PasswordField password = new PasswordField();
        password.setPromptText("Enter password");
        password.setMaxWidth(250);

        // Login Button
        Button loginBtn = new Button("LOGIN");
        loginBtn.setStyle("-fx-background-color: #0B3D91; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");
        loginBtn.setPrefWidth(200);

        // Login Action
        loginBtn.setOnAction(e -> {
            String user = username.getText();
            String pass = password.getText();

            if (user.equals("khalil") && pass.equals("khalil123")) {
                stage.close();
                new HomePage().showPage(new Stage());
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText("Incorrect Username or Password!");
                alert.setContentText("Please try again.");
                alert.show();
            }
        });

        root.getChildren().addAll(title, userLabel, username, passLabel, password, loginBtn);

        Scene scene = new Scene(root, 800, 600);
        stage.setScene(scene);

        // ------------------------------------
        // 🔥 FULL SCREEN ENABLED
        // ------------------------------------
        stage.setMaximized(true);      // window full maximize
        stage.setFullScreen(true);     // optional: pure full screen
        // ------------------------------------

        stage.show();
    }
}
