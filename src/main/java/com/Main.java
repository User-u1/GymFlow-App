package com;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Main class of the GymFlow application.
 * Extends JavaFX Application to start and display the graphical interface.
 */
public class Main extends Application {

    /**
     * Starts the application and loads the dashboard as the first screen.
     * The Stage represents the main window, while the Scene contains the user
     * interface loaded from the dashboard FXML file.
     */
    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/fxml/dashboard.fxml"));

        Scene scene = new Scene(loader.load());

        // Sets the window title and displays the application.
        stage.setTitle("GymFlow - Gym Management System");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Main entry point of the program.
     * Calls launch() to initialise the JavaFX application.
     */
    public static void main(String[] args) {
        launch(args);
    }
}
