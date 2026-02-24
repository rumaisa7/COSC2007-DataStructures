package bagelcalculator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class BagelShopApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load the FXML file
        FXMLLoader loader = new FXMLLoader(getClass().getResource("SheridanBagelShop.fxml"));
        
        // Set up the Scene
        primaryStage.setScene(new Scene(loader.load()));
        primaryStage.setTitle("Sheridan Bagel Shop");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args); // Launch the JavaFX application
    }
}
