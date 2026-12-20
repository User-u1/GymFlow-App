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

    private ObservableList<Member> memberList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        cmbMembership.setItems(FXCollections.observableArrayList(
                "Monthly", "Annual", "Student"));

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

        colJoinDate.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(
                        DateUtil.formatDate(cell.getValue().getJoinDate())));

        memberList.setAll(memberService.getAllMembers());
        tableMembers.setItems(memberList);
    }

    @FXML
    private void handleAddMember() {

        try {
            int id = Integer.parseInt(txtMemberId.getText());

            Member member = new Member(
                    id,
                    txtName.getText(),
                    txtEmail.getText(),
                    txtPhone.getText(),
                    cmbMembership.getValue(),
                    DateUtil.formatToday());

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
