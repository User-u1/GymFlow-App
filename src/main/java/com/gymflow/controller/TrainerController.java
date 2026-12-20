package com.gymflow.controller;

import com.gymflow.model.Trainer;
import com.gymflow.service.TrainerService;
import com.gymflow.util.DateUtil;
import com.gymflow.util.NavigationUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import java.io.IOException;

public class TrainerController {

    @FXML
    private TextField txtTrainerId;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtEmail;
    @FXML
    private TextField txtPhone;
    @FXML
    private TextField txtSearch;

    @FXML
    private ComboBox<String> cmbSpecialisation;

    @FXML
    private TableView<Trainer> tableTrainers;
    @FXML
    private TableColumn<Trainer, Integer> colTrainerId;
    @FXML
    private TableColumn<Trainer, String> colName;
    @FXML
    private TableColumn<Trainer, String> colEmail;
    @FXML
    private TableColumn<Trainer, String> colPhone;
    @FXML
    private TableColumn<Trainer, String> colSpecialisation;
    @FXML
    private TableColumn<Trainer, String> colHireDate;

    private TrainerService trainerService = new TrainerService();

    private ObservableList<Trainer> trainerList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        cmbSpecialisation.setItems(FXCollections.observableArrayList(
                "Personal Training", "Strength Training",
                "Cardio", "Yoga", "Fitness"));

        colTrainerId.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleObjectProperty<>(
                        cell.getValue().getTrainerId()));

        colName.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getName()));

        colEmail.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getEmail()));

        colPhone.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getPhone()));

        colSpecialisation.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getSpecialisation()));

        colHireDate.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(
                        DateUtil.formatDate(cell.getValue().getHireDate())));

        trainerList.setAll(trainerService.getAllTrainers());
        tableTrainers.setItems(trainerList);
    }

    @FXML
    private void handleAddTrainer() {

        try {
            int id = Integer.parseInt(txtTrainerId.getText());

            Trainer trainer = new Trainer(
                    id,
                    txtName.getText(),
                    txtEmail.getText(),
                    txtPhone.getText(),
                    cmbSpecialisation.getValue(),
                    DateUtil.formatToday());

            trainerService.addTrainer(trainer);
            trainerList.setAll(trainerService.getAllTrainers());

            handleClearFields();

            showMessage("Success", "Trainer added successfully.");

        } catch (NumberFormatException e) {
            showMessage("Error", "Please enter a valid trainer ID.");
        } catch (IllegalArgumentException e) {
            showMessage("Error", e.getMessage());
        }
    }

    @FXML
    private void handleUpdateTrainer() {

        try {
            int id = Integer.parseInt(txtTrainerId.getText());

            Trainer existingTrainer = null;

            for (Trainer trainer : trainerService.getAllTrainers()) {
                if (trainer.getTrainerId() == id) {
                    existingTrainer = trainer;
                    break;
                }
            }

            if (existingTrainer == null) {
                showMessage("Error", "Trainer not found.");
                return;
            }

            Trainer trainer = new Trainer(
                    id,
                    txtName.getText(),
                    txtEmail.getText(),
                    txtPhone.getText(),
                    cmbSpecialisation.getValue(),
                    existingTrainer.getHireDate());

            trainerService.updateTrainer(trainer);
            trainerList.setAll(trainerService.getAllTrainers());

            handleClearFields();

            showMessage("Success", "Trainer updated successfully.");

        } catch (NumberFormatException e) {
            showMessage("Error", "Please enter a valid trainer ID.");
        } catch (IllegalArgumentException e) {
            showMessage("Error", e.getMessage());
        }
    }

    @FXML
    private void handleDeleteTrainer() {

        try {
            int id = Integer.parseInt(txtTrainerId.getText());

            trainerService.deleteTrainer(id);
            trainerList.setAll(trainerService.getAllTrainers());

            handleClearFields();

            showMessage("Success", "Trainer deleted successfully.");

        } catch (NumberFormatException e) {
            showMessage("Error", "Please enter a valid trainer ID.");
        } catch (IllegalArgumentException e) {
            showMessage("Error", e.getMessage());
        }
    }

    @FXML
    private void handleClearFields() {
        txtTrainerId.clear();
        txtName.clear();
        txtEmail.clear();
        txtPhone.clear();
        cmbSpecialisation.setValue(null);
    }

    @FXML
    private void handleSearch() {

        String searchText = txtSearch.getText().toLowerCase();

        ObservableList<Trainer> results = FXCollections.observableArrayList();

        for (Trainer trainer : trainerService.getAllTrainers()) {

            if (trainer.getName().toLowerCase().contains(searchText)
                    || trainer.getSpecialisation().toLowerCase()
                            .contains(searchText)) {
                results.add(trainer);
            }
        }

        tableTrainers.setItems(results);
    }

    @FXML
    private void handleShowAll() {
        tableTrainers.setItems(trainerList);
        txtSearch.clear();
    }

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

    private void showMessage(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
