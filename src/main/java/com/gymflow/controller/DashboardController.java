package com.gymflow.controller;

import com.gymflow.model.FitnessClass;
import com.gymflow.model.Trainer;
import com.gymflow.repository.MemberRepository;
import com.gymflow.repository.FitnessClassRepository;
import com.gymflow.repository.BookingRepository;
import com.gymflow.repository.TrainerRepository;
import com.gymflow.util.DateUtil;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.SimpleStringProperty;

import java.io.IOException;
import java.time.LocalDate;

/**
 * Controls the dashboard screen and displays an overview of gym activity.
 * Retrieves information from the repositories and updates the dashboard.
 */
public class DashboardController {

        @FXML
        private Label lblTotalMembers;

        @FXML
        private Label lblUpcomingClasses;

        @FXML
        private Label lblActiveBookings;

        @FXML
        private TableView<FitnessClass> tableUpcomingClasses;

        @FXML
        private TableColumn<FitnessClass, String> colClass;

        @FXML
        private TableColumn<FitnessClass, String> colTrainer;

        @FXML
        private TableColumn<FitnessClass, String> colDate;

        @FXML
        private TableColumn<FitnessClass, String> colAvailableSpaces;

        // Repository objects provide access to the stored application data.
        private MemberRepository memberRepository = new MemberRepository();
        private FitnessClassRepository classRepository = new FitnessClassRepository();
        private BookingRepository bookingRepository = new BookingRepository();
        private TrainerRepository trainerRepository = new TrainerRepository();

        /**
         * Initialises the dashboard table and loads the latest information.
         * Each column is connected to the relevant fitness class data.
         */
        @FXML
        public void initialize() {

                colClass.setCellValueFactory(
                                cell -> new SimpleStringProperty(
                                                cell.getValue().getClassName()));

                // Finds the trainer's name using the trainer ID stored in the class.
                colTrainer.setCellValueFactory(
                                cell -> new SimpleStringProperty(
                                                getTrainerName(cell.getValue().getTrainerId())));

                // Formats the class date before displaying it.
                colDate.setCellValueFactory(
                                cell -> new SimpleStringProperty(
                                                DateUtil.formatDate(cell.getValue().getDate())));

                colAvailableSpaces.setCellValueFactory(
                                cell -> new SimpleStringProperty(
                                                String.valueOf(getAvailableSpaces(cell.getValue()))));

                loadDashboard();
        }

        // Loads the dashboard statistics and upcoming fitness classes.
        private void loadDashboard() {

                // Updates the total number of registered members and bookings.
                lblTotalMembers.setText(
                                String.valueOf(memberRepository.getAllMembers().size()));

                lblActiveBookings.setText(
                                String.valueOf(bookingRepository.getAllBookings().size()));

                ObservableList<FitnessClass> upcomingClasses = FXCollections.observableArrayList();

                // Only classes scheduled for today or a future date are displayed.
                for (FitnessClass fitnessClass : classRepository.getAllClasses()) {

                        try {
                                LocalDate classDate = DateUtil.parseStoredDate(fitnessClass.getDate());

                                if (!classDate.isBefore(LocalDate.now())) {
                                        upcomingClasses.add(fitnessClass);
                                }

                        } catch (IllegalArgumentException e) {
                                // Skips classes with invalid dates instead of stopping the dashboard.
                                System.out.println(
                                                "Skipping class with invalid date: "
                                                                + fitnessClass.getClassId());
                        }
                }

                // Updates the upcoming class count and table.
                lblUpcomingClasses.setText(
                                String.valueOf(upcomingClasses.size()));

                tableUpcomingClasses.setItems(upcomingClasses);
        }

        /**
         * Finds a trainer's name using their ID.
         * Returns "Unknown" if no matching trainer is found.
         */
        private String getTrainerName(int trainerId) {

                for (Trainer trainer : trainerRepository.getAllTrainers()) {
                        if (trainer.getTrainerId() == trainerId) {
                                return trainer.getName();
                        }
                }

                return "Unknown";
        }

        /**
         * Calculates how many spaces remain in a fitness class by comparing its
         * capacity with the number of bookings.
         */
        private int getAvailableSpaces(FitnessClass fitnessClass) {

                int totalBookings = 0;

                for (com.gymflow.model.Booking booking : bookingRepository.getAllBookings()) {

                        if (booking.getClassId() == fitnessClass.getClassId()) {
                                totalBookings++;
                        }
                }

                return Math.max(
                                0,
                                fitnessClass.getCapacity() - totalBookings);
        }

        // Navigation methods load the selected section of the application.

        @FXML
        private void handleMembers(ActionEvent event) throws IOException {
                loadScreen(event, "/fxml/members.fxml");
        }

        @FXML
        private void handleDashboard(ActionEvent event) throws IOException {
                loadScreen(event, "/fxml/dashboard.fxml");
        }

        @FXML
        private void handleTrainers(ActionEvent event) throws IOException {
                loadScreen(event, "/fxml/trainers.fxml");
        }

        @FXML
        private void handleClasses(ActionEvent event) throws IOException {
                loadScreen(event, "/fxml/classes.fxml");
        }

        @FXML
        private void handleBookings(ActionEvent event) throws IOException {
                loadScreen(event, "/fxml/bookings.fxml");
        }

        @FXML
        private void handleWorkouts(ActionEvent event) throws IOException {
                loadScreen(event, "/fxml/workouts.fxml");
        }

        @FXML
        private void handleReports(ActionEvent event) throws IOException {
                loadScreen(event, "/fxml/reports.fxml");
        }

        // Loads an FXML screen and displays it in the current application window.
        private void loadScreen(ActionEvent event, String path)
                        throws IOException {

                FXMLLoader loader = new FXMLLoader(getClass().getResource(path));

                Scene scene = new Scene(loader.load());

                Stage stage = (Stage) ((Node) event.getSource())
                                .getScene().getWindow();

                stage.setScene(scene);
                stage.show();
        }
}
