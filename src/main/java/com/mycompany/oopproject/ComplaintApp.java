/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oopproject;

/**
 *
 * @author user
 */
import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.function.Function;

public class ComplaintApp extends Application {
    private final ObservableList<Complaint> complaints = FXCollections.observableArrayList();
    private final ComboBox<String> categoryBox = new ComboBox<>();
    private final TextArea descriptionArea = new TextArea();
    private final ComboBox<String> statusBox = new ComboBox<>();
    private final TableView<Complaint> table = new TableView<>(complaints);
    private final Label message = new Label("Fill in the form to submit a complaint.");
    private int nextNumber = 1;

    @Override
    public void start(Stage stage) {
        Label title = new Label("Hostel Maintenance & Complaint System");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        categoryBox.getItems().addAll("Electrical", "Plumbing", "Furniture", "Other");
        categoryBox.setPromptText("Choose category");
        descriptionArea.setPromptText("Describe the problem, e.g. broken light switch");
        descriptionArea.setPrefRowCount(3);
        Button submit = new Button("Submit Complaint");
        submit.setOnAction(e -> submitComplaint());
        VBox form = new VBox(8, new Label("Category"), categoryBox,
                new Label("Description"), descriptionArea, submit);

        addColumn("ID", 70, Complaint::getComplaintId);
        addColumn("Category", 100, Complaint::getCategory);
        addColumn("Description", 270, Complaint::getDescription);
        addColumn("Date", 100, c -> c.getComplaintDate().toString());
        addColumn("Status", 100, Complaint::getStatus);
        table.setPlaceholder(new Label("No complaints yet"));

        statusBox.getItems().addAll("Submitted", "Received", "In Progress", "Resolved");
        statusBox.setPromptText("New status");
        Button update = new Button("Update Status");
        update.setOnAction(e -> updateStatus());
        Button view = new Button("View Details");
        view.setOnAction(e -> viewDetails());
        HBox actions = new HBox(8, statusBox, update, view);

        VBox root = new VBox(12, title, form, table, actions, message);
        root.setPadding(new Insets(16));
        VBox.setVgrow(table, Priority.ALWAYS);

        stage.setTitle("Complaint Management");
        stage.setScene(new Scene(root, 680, 600));
        stage.show();
    }

    private void addColumn(String name, int width, Function<Complaint, String> value) {
        TableColumn<Complaint, String> column = new TableColumn<>(name);
        column.setPrefWidth(width);
        column.setCellValueFactory(d -> new SimpleStringProperty(value.apply(d.getValue())));
        table.getColumns().add(column);
    }

    private void submitComplaint() {
        String category = categoryBox.getValue();
        String description = descriptionArea.getText().trim();
        if (category == null || description.isEmpty()) {
            message.setText("Please choose a category and enter a description.");
            return;
        }
        String id = String.format("C%03d", nextNumber++);
        Complaint complaint = new Complaint(id, description, category);
        complaint.submitComplaint();
        complaints.add(complaint);
        categoryBox.setValue(null);
        descriptionArea.clear();
        message.setText("Complaint " + id + " submitted successfully.");
    }

    private void updateStatus() {
        Complaint selected = table.getSelectionModel().getSelectedItem();
        if (selected == null || statusBox.getValue() == null) {
            message.setText("Select a complaint in the table and a new status.");
            return;
        }
        selected.updateStatus(statusBox.getValue());
        table.refresh();
        message.setText(selected.getComplaintId() + " is now " + selected.getStatus() + ".");
    }

    private void viewDetails() {
        Complaint selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            message.setText("Select a complaint in the table first.");
            return;
        }
        Alert alert = new Alert(Alert.AlertType.INFORMATION, selected.getDetails());
        alert.setHeaderText("Complaint Details");
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
