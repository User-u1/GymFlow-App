package com.gymflow.util;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

/**
 * Provides a shared method for navigating between screens in the GymFlow JavaFX
 * application.
 */
public class NavigationUtil {

    /**
     * Loads the FXML file for the selected screen and
     * updates the current window to display it.
     *
     * @param event the action that triggered the navigation
     * @param path  the location of the FXML file to load
     * @throws IOException if the FXML file cannot be loaded
     */
    public static void navigate(ActionEvent event, String path) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                NavigationUtil.class.getResource(path));

        Scene scene = new Scene(loader.load());

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }
}
