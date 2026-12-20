package com.gymflow.controller;

import com.gymflow.model.FitnessClass;
import com.gymflow.model.Trainer;
import com.gymflow.repository.TrainerRepository;
import com.gymflow.service.FitnessClassService;
import com.gymflow.util.DateUtil;
import com.gymflow.util.NavigationUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import java.io.IOException;
import java.util.ArrayList;

public class FitnessClassController {

    @FXML
    private TextField txtClassId;
    @FXML
    private TextField txtClassName;
    @FXML
    private TextField txtDate;
    @FXML
    private TextField txtTime;
    @FXML
    private TextField txtCapacity;
    @FXML
    private TextField txtDescription;
    @FXML
    private TextField txtSearch;

    @FXML
    private ComboBox<Trainer> cmbTrainer;

    @FXML
    private TableView<FitnessClass> tableClasses;
    @FXML
    private TableColumn<FitnessClass, Integer> colClassId;
    @FXML
    private TableColumn<FitnessClass, String> colClassName;
    @FXML
    private TableColumn<FitnessClass, Integer> colTrainerId;
    @FXML
    private TableColumn<FitnessClass, String> colDate;
    @FXML
    private TableColumn<FitnessClass, String> colTime;
    @FXML
    private TableColumn<FitnessClass, Integer> colCapacity;

    private FitnessClassService classService = new FitnessClassService();
    private TrainerRepository trainerRepository = new TrainerRepository();

    private ObservableList<FitnessClass> classList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        ArrayList<Trainer> trainers = trainerRepository.getAllTrainers();
        cmbTrainer.setItems(FXCollections.observableArrayList(trainers));

        colClassId.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleObjectProperty<>(
                        cell.getValue().getClassId()));

        colClassName.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getClassName()));

        colTrainerId.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleObjectProperty<>(
                        cell.getValue().getTrainerId()));

        colDate.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(
                        DateUtil.formatDate(cell.getValue().getDate())));

        colTime.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getTime()));

        colCapacity.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleObjectProperty<>(
                        cell.getValue().getCapacity()));

        classList.setAll(classService.getAllClasses());
        tableClasses.setItems(classList);
    }

    @FXML
    private void handleAddClass() {

        try {
            int id = Integer.parseInt(txtClassId.getText());
            int capacity = Integer.parseInt(txtCapacity.getText());

            Trainer trainer = cmbTrainer.getValue();

            if (trainer == null) {
                showMessage("Error", "Please select a trainer.");
                return;
            }

            FitnessClass fitnessClass = new FitnessClass(
                    id,
                    txtClassName.getText(),
                    trainer.getTrainerId(),
                    txtDate.getText().trim(),
                    txtTime.getText(),
                    capacity,
                    txtDescription.getText());

            classService.addClass(fitnessClass);
            classList.setAll(classService.getAllClasses());

            handleClearFields();

            showMessage("Success", "Fitness class added successfully.");

        } catch (NumberFormatException e) {
            showMessage("Error", "Please enter valid numbers for ID and capacity.");
        } catch (IllegalArgumentException e) {
            showMessage("Error", e.getMessage());
        }
    }

    @FXML
    private void handleUpdateClass() {

        try {
            int id = Integer.parseInt(txtClassId.getText());
            int capacity = Integer.parseInt(txtCapacity.getText());

            Trainer trainer = cmbTrainer.getValue();

            if (trainer == null) {
                showMessage("Error", "Please select a trainer.");
                return;
            }

            FitnessClass fitnessClass = new FitnessClass(
                    id,
                    txtClassName.getText(),
                    trainer.getTrainerId(),
                    txtDate.getText().trim(),
                    txtTime.getText(),
                    capacity,
                    txtDescription.getText());

            classService.updateClass(fitnessClass);
            classList.setAll(classService.getAllClasses());

            handleClearFields();

            showMessage("Success", "Fitness class updated successfully.");

        } catch (NumberFormatException e) {
            showMessage("Error", "Please enter valid numbers for ID and capacity.");
        } catch (IllegalArgumentException e) {
            showMessage("Error", e.getMessage());
        }
    }

    @FXML
    private void handleDeleteClass() {

        try {
            int id = Integer.parseInt(txtClassId.getText());

            classService.deleteClass(id);
            classList.setAll(classService.getAllClasses());

            handleClearFields();

            showMessage("Success", "Fitness class deleted successfully.");

        } catch (NumberFormatException e) {
            showMessage("Error", "Please enter a valid class ID.");
        } catch (IllegalArgumentException e) {
            showMessage("Error", e.getMessage());
        }
    }

    @FXML
    private void handleClearFields() {
        txtClassId.clear();
        txtClassName.clear();
        txtDate.clear();
        txtTime.clear();
        txtCapacity.clear();
        txtDescription.clear();
        cmbTrainer.setValue(null);
    }

    @FXML
    private void handleSearch() {

        String searchText = txtSearch.getText().toLowerCase();

        ObservableList<FitnessClass> results = FXCollections.observableArrayList();

        for (FitnessClass fitnessClass : classService.getAllClasses()) {

            if (fitnessClass.getClassName().toLowerCase().contains(searchText)) {
                results.add(fitnessClass);
            }
        }

        tableClasses.setItems(results);
    }

    @FXML
    private void handleShowAll() {
        tableClasses.setItems(classList);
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
