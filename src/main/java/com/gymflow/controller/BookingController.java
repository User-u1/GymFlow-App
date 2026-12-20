package com.gymflow.controller;

import com.gymflow.model.Booking;
import com.gymflow.model.Member;
import com.gymflow.model.FitnessClass;
import com.gymflow.repository.MemberRepository;
import com.gymflow.repository.FitnessClassRepository;
import com.gymflow.service.BookingService;
import com.gymflow.util.DateUtil;
import com.gymflow.util.NavigationUtil;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import java.io.IOException;

/**
 * Controls the bookings screen and handles user interactions.
 * Connects the JavaFX interface with the booking service and repositories.
 */
public class BookingController {

    @FXML
    private TextField txtBookingId;

    @FXML
    private TextField txtBookingDate;

    @FXML
    private TextField txtSearch;

    @FXML
    private ComboBox<Member> cmbMember;

    @FXML
    private ComboBox<FitnessClass> cmbClass;

    @FXML
    private TableView<Booking> bookingTable;

    @FXML
    private TableColumn<Booking, Integer> colBookingId;

    @FXML
    private TableColumn<Booking, Integer> colMemberId;

    @FXML
    private TableColumn<Booking, Integer> colClassId;

    @FXML
    private TableColumn<Booking, String> colBookingDate;

    private BookingService bookingService;
    private ObservableList<Booking> bookingList;

    /**
     * Initialises the screen by setting up the service, table columns and data
     * needed for the booking form.
     */
    @FXML
    public void initialize() {
        bookingService = new BookingService();
        bookingList = FXCollections.observableArrayList();

        // Connects each table column to the corresponding Booking property.
        colBookingId.setCellValueFactory(
                new javafx.scene.control.cell.PropertyValueFactory<>("bookingId"));

        colMemberId.setCellValueFactory(
                new javafx.scene.control.cell.PropertyValueFactory<>("memberId"));

        colClassId.setCellValueFactory(
                new javafx.scene.control.cell.PropertyValueFactory<>("classId"));

        // Formats the booking date before displaying it in the table.
        colBookingDate.setCellValueFactory(
                cell -> new SimpleStringProperty(
                        DateUtil.formatDate(cell.getValue().getBookingDate())));

        loadMembers();
        loadClasses();
        loadBookings();
    }

    // Loads the available members into the member selection box.
    private void loadMembers() {
        MemberRepository memberRepository = new MemberRepository();
        cmbMember.setItems(
                FXCollections.observableArrayList(memberRepository.getAllMembers()));
    }

    // Loads the available fitness classes into the class selection box.
    private void loadClasses() {
        FitnessClassRepository classRepository = new FitnessClassRepository();
        cmbClass.setItems(
                FXCollections.observableArrayList(classRepository.getAllClasses()));
    }

    // Retrieves all bookings and displays them in the table.
    private void loadBookings() {
        bookingList.setAll(bookingService.getAllBookings());
        bookingTable.setItems(bookingList);
    }

    /**
     * Creates a new booking using the values entered in the form.
     * If no date is entered, the current date is used.
     */
    @FXML
    private void handleAddBooking() {
        try {
            if (txtBookingId.getText().trim().isEmpty()
                    || cmbMember.getValue() == null
                    || cmbClass.getValue() == null) {
                showAlert(Alert.AlertType.ERROR, "Please complete all booking fields.");
                return;
            }

            int bookingId = Integer.parseInt(txtBookingId.getText().trim());

            Booking booking = new Booking(
                    bookingId,
                    cmbMember.getValue().getMemberId(),
                    cmbClass.getValue().getClassId(),
                    txtBookingDate.getText().trim().isEmpty()
                            ? DateUtil.formatToday()
                            : txtBookingDate.getText().trim());

            bookingService.addBooking(booking);
            loadBookings();
            clearFields();

            showAlert(Alert.AlertType.INFORMATION, "Booking added successfully.");

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Booking ID must be a number.");
        } catch (IllegalArgumentException e) {
            showAlert(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    // Cancels the booking selected in the table.
    @FXML
    private void handleDeleteBooking() {
        Booking selectedBooking = bookingTable.getSelectionModel().getSelectedItem();

        if (selectedBooking == null) {
            showAlert(Alert.AlertType.ERROR, "Please select a booking to cancel.");
            return;
        }

        try {
            bookingService.deleteBooking(selectedBooking.getBookingId());
            loadBookings();
            clearFields();

            showAlert(Alert.AlertType.INFORMATION, "Booking cancelled successfully.");

        } catch (IllegalArgumentException e) {
            showAlert(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    // Clears the booking form when the clear button is pressed.
    @FXML
    private void handleClear() {
        clearFields();
    }

    // Resets the input fields and removes the current table selection.
    private void clearFields() {
        txtBookingId.clear();
        txtBookingDate.clear();
        cmbMember.getSelectionModel().clearSelection();
        cmbClass.getSelectionModel().clearSelection();
        bookingTable.getSelectionModel().clearSelection();
    }

    // Searches bookings by booking ID, member ID or class ID.
    @FXML
    private void handleSearch() {
        String searchText = txtSearch.getText().trim();

        if (searchText.isEmpty()) {
            loadBookings();
            return;
        }

        ObservableList<Booking> filteredBookings = FXCollections.observableArrayList();

        for (Booking booking : bookingService.getAllBookings()) {
            if (String.valueOf(booking.getBookingId()).contains(searchText)
                    || String.valueOf(booking.getMemberId()).contains(searchText)
                    || String.valueOf(booking.getClassId()).contains(searchText)) {
                filteredBookings.add(booking);
            }
        }

        bookingTable.setItems(filteredBookings);
    }

    // Clears the search field and displays all bookings again.
    @FXML
    private void handleShowAll() {
        txtSearch.clear();
        loadBookings();
    }

    // Navigation methods used to switch between the application screens.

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
    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setTitle("GymFlow");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
