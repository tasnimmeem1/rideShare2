/**
 MainApp class
 -------------
 This class is the entry point of the JavaFX application.

 It performs the following tasks:
 1. Starts the JavaFX runtime.
 2. Loads the user interface from the FXML file.
 3. Creates the main application window (Stage).
 4. Displays the ride selection interface to the user.

 The FXML file defines the layout of the GUI and connects
 the interface elements to the MainController class.
 */
package rideShare3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/main-view.fxml"));
        Scene scene = new Scene(loader.load(), 700, 500);

        stage.setTitle("Ride Selection");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}