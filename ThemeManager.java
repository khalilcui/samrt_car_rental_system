package CarRentalSystem;

import javafx.scene.Scene;

public class ThemeManager {

    public static void applyPinkTheme(Scene scene) {
        scene.getRoot().setStyle("-fx-background-color: #FFC0CB;");
    }

    public static void applyDefaultTheme(Scene scene) {
        scene.getRoot().setStyle("-fx-background-color: #FFFFFF;");
    }
}
