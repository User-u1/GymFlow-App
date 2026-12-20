package com.gymflow.controller;

import com.gymflow.model.Workout;
import com.gymflow.model.StrengthWorkout;
import com.gymflow.model.CardioWorkout;
import com.gymflow.model.Member;
import com.gymflow.repository.MemberRepository;
import com.gymflow.service.WorkoutService;
import com.gymflow.util.DateUtil;
import com.gymflow.util.NavigationUtil;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.IOException;

public class WorkoutController {

    @FXML
    private TextField txtWorkoutId;
    @FXML
    private TextField txtDate;
    @FXML
    private TextField txtDuration;
    @FXML
    private TextField txtExerciseName;
    @FXML
    private TextField txtSets;
    @FXML
    private TextField txtRepetitions;
    @FXML
    private TextField txtWeight;
    @FXML
    private TextField txtActivityType;
    @FXML
    private TextField txtDistance;
    @FXML
    private TextField txtSearch;

    @FXML
    private ComboBox<Member> cmbMember;
    @FXML
    private ComboBox<String> cmbWorkoutType;

    @FXML
    private TableView<Workout> workoutTable;
    @FXML
    private TableColumn<Workout, Integer> colWorkoutId;
    @FXML
    private TableColumn<Workout, Integer> colMemberId;
    @FXML
    private TableColumn<Workout, String> colDate;
    @FXML
    private TableColumn<Workout, Integer> colDuration;
    @FXML
    private TableColumn<Workout, String> colType;
    @FXML
    private TableColumn<Workout, String> colDetails;

    private WorkoutService workoutService;
    private MemberRepository memberRepository;
    private ObservableList<Workout> workoutList;

    @FXML
    public void initialize() {
        workoutService = new WorkoutService();
        memberRepository = new MemberRepository();
        workoutList = FXCollections.observableArrayList();

        cmbWorkoutType.setItems(FXCollections.observableArrayList(
                "Strength", "Cardio"));

        cmbMember.setItems(FXCollections.observableArrayList(
                memberRepository.getAllMembers()));

        colWorkoutId.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(
                data.getValue().getWorkoutId()).asObject());

        colMemberId.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(
                data.getValue().getMemberId()).asObject());

        colDate.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                DateUtil.formatDate(data.getValue().getDate())));

        colDuration.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(
                data.getValue().getDuration()).asObject());

        colType.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                data.getValue() instanceof StrengthWorkout
                        ? "Strength"
                        : "Cardio"));

        colDetails.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                data.getValue().getWorkoutDetails()));

        loadWorkouts();
    }

    private void loadWorkouts() {
        workoutList.setAll(workoutService.getAllWorkouts());
        workoutTable.setItems(workoutList);
    }

    @FXML
    private void handleAddWorkout() {
        try {
            if (cmbMember.getValue() == null || cmbWorkoutType.getValue() == null) {
                showAlert("Error", "Please select a member and workout type.");
                return;
            }

            int workoutId = Integer.parseInt(txtWorkoutId.getText());
            int memberId = cmbMember.getValue().getMemberId();
            String date = txtDate.getText().trim();
            int duration = Integer.parseInt(txtDuration.getText());

            Workout workout;

            if (cmbWorkoutType.getValue().equals("Strength")) {
                workout = new StrengthWorkout(
                        workoutId,
                        memberId,
                        date,
                        duration,
                        txtExerciseName.getText(),
                        Integer.parseInt(txtSets.getText()),
                        Integer.parseInt(txtRepetitions.getText()),
                        Double.parseDouble(txtWeight.getText()));
            } else {
                workout = new CardioWorkout(
                        workoutId,
                        memberId,
                        date,
                        duration,
                        txtActivityType.getText(),
                        Double.parseDouble(txtDistance.getText()));
            }

            workoutService.addWorkout(workout);
            loadWorkouts();
            handleClearWorkout();
            showAlert("Success", "Workout added successfully.");

        } catch (NumberFormatException e) {
            showAlert("Error", "Please enter valid numbers.");
        } catch (Exception e) {
            showAlert("Error", e.getMessage());
        }
    }

    @FXML
    private void handleUpdateWorkout() {
        try {
            if (cmbMember.getValue() == null || cmbWorkoutType.getValue() == null) {
                showAlert("Error", "Please select a member and workout type.");
                return;
            }

            int workoutId = Integer.parseInt(txtWorkoutId.getText());
            int memberId = cmbMember.getValue().getMemberId();
            String date = txtDate.getText().trim();
            int duration = Integer.parseInt(txtDuration.getText());

            Workout workout;

            if (cmbWorkoutType.getValue().equals("Strength")) {
                workout = new StrengthWorkout(
                        workoutId, memberId, date, duration,
                        txtExerciseName.getText(),
                        Integer.parseInt(txtSets.getText()),
                        Integer.parseInt(txtRepetitions.getText()),
                        Double.parseDouble(txtWeight.getText()));
            } else {
                workout = new CardioWorkout(
                        workoutId, memberId, date, duration,
                        txtActivityType.getText(),
                        Double.parseDouble(txtDistance.getText()));
            }

            workoutService.updateWorkout(workout);
            loadWorkouts();
            handleClearWorkout();
            showAlert("Success", "Workout updated successfully.");

        } catch (NumberFormatException e) {
            showAlert("Error", "Please enter valid numbers.");
        } catch (Exception e) {
            showAlert("Error", e.getMessage());
        }
    }

    @FXML
    private void handleDeleteWorkout() {
        try {
            int workoutId = Integer.parseInt(txtWorkoutId.getText());

            workoutService.deleteWorkout(workoutId);
            loadWorkouts();
            handleClearWorkout();
            showAlert("Success", "Workout deleted successfully.");

        } catch (NumberFormatException e) {
            showAlert("Error", "Please enter a valid workout ID.");
        } catch (Exception e) {
            showAlert("Error", e.getMessage());
        }
    }

    @FXML
    private void handleSelectWorkout() {
        Workout workout = workoutTable.getSelectionModel().getSelectedItem();

        if (workout == null) {
            return;
        }

        txtWorkoutId.setText(String.valueOf(workout.getWorkoutId()));
        txtDate.setText(DateUtil.formatDate(workout.getDate()));
        txtDuration.setText(String.valueOf(workout.getDuration()));

        for (Member member : cmbMember.getItems()) {
            if (member.getMemberId() == workout.getMemberId()) {
                cmbMember.setValue(member);
                break;
            }
        }

        if (workout instanceof StrengthWorkout) {
            StrengthWorkout strength = (StrengthWorkout) workout;

            cmbWorkoutType.setValue("Strength");
            txtExerciseName.setText(strength.getExerciseName());
            txtSets.setText(String.valueOf(strength.getSets()));
            txtRepetitions.setText(String.valueOf(strength.getRepetitions()));
            txtWeight.setText(String.valueOf(strength.getWeight()));

            txtActivityType.clear();
            txtDistance.clear();

        } else if (workout instanceof CardioWorkout) {
            CardioWorkout cardio = (CardioWorkout) workout;

            cmbWorkoutType.setValue("Cardio");
            txtActivityType.setText(cardio.getActivityType());
            txtDistance.setText(String.valueOf(cardio.getDistance()));

            txtExerciseName.clear();
            txtSets.clear();
            txtRepetitions.clear();
            txtWeight.clear();
        }
    }

    @FXML
    private void handleSearchWorkout() {
        String search = txtSearch.getText().trim();

        if (search.isEmpty()) {
            loadWorkouts();
            return;
        }

        ObservableList<Workout> results = FXCollections.observableArrayList();

        for (Workout workout : workoutService.getAllWorkouts()) {
            if (String.valueOf(workout.getWorkoutId()).contains(search)
                    || String.valueOf(workout.getMemberId()).contains(search)
                    || workout.getWorkoutDetails().toLowerCase().contains(search.toLowerCase())) {
                results.add(workout);
            }
        }

        workoutTable.setItems(results);
    }

    @FXML
    private void handleShowAllWorkouts() {
        loadWorkouts();
        txtSearch.clear();
    }

    @FXML
    private void handleClearWorkout() {
        txtWorkoutId.clear();
        txtDate.clear();
        txtDuration.clear();
        txtExerciseName.clear();
        txtSets.clear();
        txtRepetitions.clear();
        txtWeight.clear();
        txtActivityType.clear();
        txtDistance.clear();

        cmbMember.setValue(null);
        cmbWorkoutType.setValue(null);
        workoutTable.getSelectionModel().clearSelection();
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

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
