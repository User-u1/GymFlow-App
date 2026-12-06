package com.gymflow.controller;

import com.gymflow.model.Member;
import com.gymflow.service.MemberService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import java.io.IOException;

import java.time.LocalDate;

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
                        cell.getValue().getJoinDate()));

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
                    LocalDate.now().toString());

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

            Member member = new Member(
                    id,
                    txtName.getText(),
                    txtEmail.getText(),
                    txtPhone.getText(),
                    cmbMembership.getValue(),
                    LocalDate.now().toString());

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

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/dashboard.fxml"));

        Scene scene = new Scene(loader.load());

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }

    private void showMessage(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
