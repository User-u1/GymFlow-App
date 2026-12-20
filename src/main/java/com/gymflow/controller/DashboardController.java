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

        private MemberRepository memberRepository = new MemberRepository();
        private FitnessClassRepository classRepository = new FitnessClassRepository();
        private BookingRepository bookingRepository = new BookingRepository();
        private TrainerRepository trainerRepository = new TrainerRepository();

        @FXML
        public void initialize() {

                colClass.setCellValueFactory(
                                cell -> new SimpleStringProperty(
                                                cell.getValue().getClassName()));

                colTrainer.setCellValueFactory(
                                cell -> new SimpleStringProperty(
                                                getTrainerName(cell.getValue().getTrainerId())));

                colDate.setCellValueFactory(
                                cell -> new SimpleStringProperty(
                                                DateUtil.formatDate(cell.getValue().getDate())));

                colAvailableSpaces.setCellValueFactory(
                                cell -> new SimpleStringProperty(
                                                String.valueOf(getAvailableSpaces(cell.getValue()))));

                loadDashboard();
        }

        private void loadDashboard() {

                lblTotalMembers.setText(
                                String.valueOf(memberRepository.getAllMembers().size()));

                lblActiveBookings.setText(
                                String.valueOf(bookingRepository.getAllBookings().size()));

                ObservableList<FitnessClass> upcomingClasses = FXCollections.observableArrayList();

                for (FitnessClass fitnessClass : classRepository.getAllClasses()) {

                        try {
                                LocalDate classDate = DateUtil.parseStoredDate(fitnessClass.getDate());

                                if (!classDate.isBefore(LocalDate.now())) {
                                        upcomingClasses.add(fitnessClass);
                                }

                        } catch (IllegalArgumentException e) {
                                System.out.println(
                                                "Skipping class with invalid date: "
                                                                + fitnessClass.getClassId());
                        }
                }

                lblUpcomingClasses.setText(
                                String.valueOf(upcomingClasses.size()));

                tableUpcomingClasses.setItems(upcomingClasses);
        }

        private String getTrainerName(int trainerId) {

                for (Trainer trainer : trainerRepository.getAllTrainers()) {
                        if (trainer.getTrainerId() == trainerId) {
                                return trainer.getName();
                        }
                }

                return "Unknown";
        }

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
