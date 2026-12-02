package com;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Label message = new Label("GymFlow - JavaFX is working");

        StackPane root = new StackPane(message);
        Scene scene = new Scene(root, 500, 300);

        stage.setTitle("GymFlow Test");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}