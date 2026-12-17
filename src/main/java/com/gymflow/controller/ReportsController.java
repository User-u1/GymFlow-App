package com.gymflow.controller;

import com.gymflow.service.ReportService;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class ReportsController {

    @FXML
    private Label lblTotalMembers;
    @FXML
    private Label lblTotalTrainers;
    @FXML
    private Label lblTotalClasses;
    @FXML
    private Label lblTotalBookings;
    @FXML
    private Label lblTotalWorkouts;
    @FXML
    private Label lblStrengthWorkouts;
    @FXML
    private Label lblCardioWorkouts;

    private ReportService reportService;

    @FXML
    public void initialize() {
        reportService = new ReportService();
        loadReports();
    }

    private void loadReports() {
        lblTotalMembers.setText(String.valueOf(reportService.getTotalMembers()));
        lblTotalTrainers.setText(String.valueOf(reportService.getTotalTrainers()));
        lblTotalClasses.setText(String.valueOf(reportService.getTotalClasses()));
        lblTotalBookings.setText(String.valueOf(reportService.getTotalBookings()));
        lblTotalWorkouts.setText(String.valueOf(reportService.getTotalWorkouts()));
        lblStrengthWorkouts.setText(String.valueOf(reportService.getTotalStrengthWorkouts()));
        lblCardioWorkouts.setText(String.valueOf(reportService.getTotalCardioWorkouts()));
    }

    @FXML
    private void handleRefreshReports() {
        loadReports();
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
}
