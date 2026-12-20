package com.gymflow.controller;

import com.gymflow.model.Member;
import com.gymflow.service.MemberService;
import com.gymflow.util.DateUtil;
import com.gymflow.util.NavigationUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import java.io.IOException;

/**
 * Controls the members screen and handles user interactions.
 * Uses MemberService to manage member information.
 */
public class MemberController {

    @FXML
    private TextField txtMemberId;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtEmail;
    @FXML
    private TextField txtPhone;
    @FXML
    private TextField txtSearch;

    @FXML
    private ComboBox<String> cmbMembership;

    @FXML
    private TableView<Member> tableMembers;
    @FXML
    private TableColumn<Member, Integer> colMemberId;
    @FXML
    private TableColumn<Member, String> colName;
    @FXML
    private TableColumn<Member, String> colEmail;
    @FXML
    private TableColumn<Member, String> colPhone;
    @FXML
    private TableColumn<Member, String> colMembership;
    @FXML
    private TableColumn<Member, String> colJoinDate;

    private MemberService memberService = new MemberService();

    // Stores the members displayed in the table.
    private ObservableList<Member> memberList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        // Provides the available membership types in the selection box.
        cmbMembership.setItems(FXCollections.observableArrayList(
                "Monthly", "Annual", "Student"));

        // Connects each table column to the corresponding Member property.
        colMemberId.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleObjectProperty<>(
                        cell.getValue().getMemberId()));

        colName.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getName()));

        colEmail.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getEmail()));

        colPhone.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getPhone()));

        colMembership.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getMembershipType()));

        // Converts stored dates into the application's display format.
        colJoinDate.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(
                        DateUtil.formatDate(cell.getValue().getJoinDate())));

        // Loads existing members when the screen opens.
        memberList.setAll(memberService.getAllMembers());
        tableMembers.setItems(memberList);
    }

    @FXML
    private void handleAddMember() {

        try {
            int id = Integer.parseInt(txtMemberId.getText());

            // Creates a new member using the information entered in the form.
            Member member = new Member(
                    id,
                    txtName.getText(),
                    txtEmail.getText(),
                    txtPhone.getText(),
                    cmbMembership.getValue(),
                    DateUtil.formatToday());

            // Saves the member and refreshes the table.
            memberService.addMember(member);
            memberList.setAll(memberService.getAllMembers());

            handleClearFields();

            showMessage("Success", "Member added successfully.");

        } catch (NumberFormatException e) {
            showMessage("Error", "Please enter a valid member ID.");
        } catch (IllegalArgumentException e) {
            showMessage("Error", e.getMessage());
        }
    }

    @FXML
    private void handleUpdateMember() {

        try {
            int id = Integer.parseInt(txtMemberId.getText());

            Member existingMember = null;

            // Finds the existing member so their original join date can be preserved.
            for (Member member : memberService.getAllMembers()) {
                if (member.getMemberId() == id) {
                    existingMember = member;
                    break;
                }
            }

            if (existingMember == null) {
                showMessage("Error", "Member not found.");
                return;
            }

            // Creates an updated member while keeping the original join date.
            Member member = new Member(
                    id,
                    txtName.getText(),
                    txtEmail.getText(),
                    txtPhone.getText(),
                    cmbMembership.getValue(),
                    existingMember.getJoinDate());

            memberService.updateMember(member);
            memberList.setAll(memberService.getAllMembers());

            handleClearFields();

            showMessage("Success", "Member updated successfully.");

        } catch (NumberFormatException e) {
            showMessage("Error", "Please enter a valid member ID.");
        } catch (IllegalArgumentException e) {
            showMessage("Error", e.getMessage());
        }
    }

    @FXML
    private void handleDeleteMember() {

        try {
            int id = Integer.parseInt(txtMemberId.getText());

            // Deletes the member using the ID entered in the form.
            memberService.deleteMember(id);
            memberList.setAll(memberService.getAllMembers());

            handleClearFields();

            showMessage("Success", "Member deleted successfully.");

        } catch (NumberFormatException e) {
            showMessage("Error", "Please enter a valid member ID.");
        } catch (IllegalArgumentException e) {
            showMessage("Error", e.getMessage());
        }
    }

    @FXML
    private void handleClearFields() {
        txtMemberId.clear();
        txtName.clear();
        txtEmail.clear();
        txtPhone.clear();
        cmbMembership.setValue(null);
    }

    @FXML
    private void handleSearch() {

        String searchText = txtSearch.getText().toLowerCase();

        ObservableList<Member> results = FXCollections.observableArrayList();

        // Searches members by name or email address.
        for (Member member : memberService.getAllMembers()) {
            if (member.getName().toLowerCase().contains(searchText)
                    || member.getEmail().toLowerCase().contains(searchText)) {
                results.add(member);
            }
        }

        tableMembers.setItems(results);
    }

    @FXML
    private void handleShowAll() {
        tableMembers.setItems(memberList);
        txtSearch.clear();
    }

    // Navigation methods open the different sections of GymFlow.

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

    // Displays a message to the user using a JavaFX alert window.
    private void showMessage(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
