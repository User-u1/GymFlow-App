package com.gymflow.controller;

import com.gymflow.service.ReportService;
import com.gymflow.util.NavigationUtil;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import java.io.IOException;

/**
 * Controls the reports screen and displays statistics about GymFlow.
 * Uses ReportService to retrieve the information shown on the screen.
 */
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
        // Creates the service and loads the initial report data.
        reportService = new ReportService();
        loadReports();
    }

    // Retrieves the latest statistics and updates the labels on the screen.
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
        // Reloads the statistics when the refresh button is pressed.
        loadReports();
    }

    // Navigation methods switch between the different application screens.

    @FXML
    private void handleDashboard(ActionEvent event) throws IOException {
        NavigationUtil.navigate(event, "/fxml/dashboard.fxml");
    }

    @FXML
    private void handleMembers(ActionEvent event) throws IOException {
        NavigationUtil.navigate(event, "/fxml/members.fxml");
    }

    @FXML
    private void handleTrainers(ActionEvent event) throws IOException {
        NavigationUtil.navigate(event, "/fxml/trainers.fxml");
    }

    @FXML
    private void handleClasses(ActionEvent event) throws IOException {
        NavigationUtil.navigate(event, "/fxml/classes.fxml");
    }

    @FXML
    private void handleBookings(ActionEvent event) throws IOException {
        NavigationUtil.navigate(event, "/fxml/bookings.fxml");
    }

    @FXML
    private void handleWorkouts(ActionEvent event) throws IOException {
        NavigationUtil.navigate(event, "/fxml/workouts.fxml");
    }

    @FXML
    private void handleReports(ActionEvent event) throws IOException {
        NavigationUtil.navigate(event, "/fxml/reports.fxml");
    }
}
