package com.gymflow.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;

import java.io.IOException;

public class DashboardController {

        @FXML
        private void handleMembers(ActionEvent event) throws IOException {

                FXMLLoader loader = new FXMLLoader(
                                getClass().getResource("/fxml/members.fxml"));

                Scene scene = new Scene(loader.load());

                Stage stage = (Stage) ((Node) event.getSource())
                                .getScene().getWindow();

                stage.setScene(scene);
                stage.show();
        }

        @FXML
        private void handleDashboard(ActionEvent event) throws IOException {

                FXMLLoader loader = new FXMLLoader(
                                getClass().getResource("/fxml/dashboard.fxml"));

                Scene scene = new Scene(loader.load());

                Stage stage = (Stage) ((Node) event.getSource())
                                .getScene().getWindow();

                stage.setScene(scene);
                stage.show();
        }

        @FXML
        private void handleTrainers(javafx.event.ActionEvent event) throws java.io.IOException {

                javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                                getClass().getResource("/fxml/trainers.fxml"));

                javafx.scene.Scene scene = new javafx.scene.Scene(loader.load());

                javafx.stage.Stage stage = (javafx.stage.Stage) ((javafx.scene.Node) event.getSource()).getScene()
                                .getWindow();

                stage.setScene(scene);
                stage.show();
        }

        @FXML
        private void handleClasses(javafx.event.ActionEvent event) throws java.io.IOException {

                javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                                getClass().getResource("/fxml/classes.fxml"));

                javafx.scene.Scene scene = new javafx.scene.Scene(loader.load());

                javafx.stage.Stage stage = (javafx.stage.Stage) ((javafx.scene.Node) event.getSource()).getScene()
                                .getWindow();

                stage.setScene(scene);
                stage.show();
        }

        @FXML
        private void handleBookings(ActionEvent event) throws IOException {

                FXMLLoader loader = new FXMLLoader(
                                getClass().getResource("/fxml/bookings.fxml"));

                Scene scene = new Scene(loader.load());

                Stage stage = (Stage) ((Node) event.getSource())
                                .getScene().getWindow();

                stage.setScene(scene);
                stage.show();
        }

        @FXML
        private void handleWorkouts(ActionEvent event) throws IOException {
                FXMLLoader loader = new FXMLLoader(
                                getClass().getResource("/fxml/workouts.fxml"));

                Scene scene = new Scene(loader.load());

                Stage stage = (Stage) ((Node) event.getSource())
                                .getScene().getWindow();

                stage.setScene(scene);
                stage.show();
        }

        @FXML
        private void handleReports(ActionEvent event) throws IOException {
                FXMLLoader loader = new FXMLLoader(
                                getClass().getResource("/fxml/reports.fxml"));

                Scene scene = new Scene(loader.load());

                Stage stage = (Stage) ((Node) event.getSource())
                                .getScene().getWindow();

                stage.setScene(scene);
                stage.show();
        }
}
