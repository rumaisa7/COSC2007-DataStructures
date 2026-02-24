package com.studentgrades;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class StudentGradeSaver extends Application {

    @Override
    public void start(Stage primaryStage) {

    	Label label = new Label("Enter the data (Name and Grade):");
        TextArea textArea = new TextArea();
        Button saveButton = new Button("Save to File");

        BorderPane root = new BorderPane();
        root.setTop(label);
        root.setCenter(textArea);
        root.setBottom(saveButton);
        BorderPane.setMargin(label, new Insets(10));
        BorderPane.setMargin(saveButton, new Insets(10));

        saveButton.setOnAction(e -> {
            String text = textArea.getText();
            if (text.isEmpty()) {
                showAlert("Error", "Text area is empty. Please enter some data.");
                return;
            }

            try {
                saveDataToFile(text, "student_grades.dat");
                showAlert("Success", "Data saved successfully to 'student_grades.dat'");
            } catch (IOException ex) {
                showAlert("Error", "Failed to save data: " + ex.getMessage());
            }
        });

        Scene scene = new Scene(root, 400, 300);
        primaryStage.setTitle("Student Grade Saver");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void saveDataToFile(String text, String fileName) throws IOException {
        String[] lines = text.split("\\n");
        double totalGrades = 0;
        int count = 0;

        try (DataOutputStream output = new DataOutputStream(new FileOutputStream(fileName))) {
            for (String line : lines) {
                String[] parts = line.split("\\s+");
                if (parts.length != 2) {
                    continue; // Skip invalid lines
                }

                String name = parts[0];
                int grade;

                try {
                    grade = Integer.parseInt(parts[1]);
                } catch (NumberFormatException e) {
                    continue; // Skip invalid grades
                }

                output.writeUTF(name);
                output.writeInt(grade);

                totalGrades += grade;
                count++;
            }

            double average = (count > 0) ? totalGrades / count : 0;
            output.writeDouble(average);
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
