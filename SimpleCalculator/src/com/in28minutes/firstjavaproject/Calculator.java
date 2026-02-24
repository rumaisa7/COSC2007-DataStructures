package com.in28minutes.firstjavaproject;

import java.awt.Button;
import java.awt.Insets;
import java.awt.Label;
import java.awt.TextField;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Calculator extends Application {

    private TextField firstOperandField;
    private TextField secondOperandField;
    private TextField resultField;

    @Override
    public void start(Stage primaryStage) {
        // Create the text fields for user input
        firstOperandField = new TextField();
        secondOperandField = new TextField();
        resultField = new TextField();
        resultField.setEditable(false);  // Make the result field read-only

        // Create labels for the text fields
        Label firstOperandLabel = new Label("First Operand:");
        Label secondOperandLabel = new Label("Second Operand:");
        Label resultLabel = new Label("Result:");

        // Create buttons for Add, Subtract, and Clear
        Button addButton = new Button("Add");
        Button subtractButton = new Button("Subtract");
        Button clearButton = new Button("Clear");

        // Set actions for buttons
        addButton.setOnAction(e -> addOperands());
        subtractButton.setOnAction(e -> subtractOperands());
        clearButton.setOnAction(e -> clearFields());

        // Arrange components in a GridPane layout
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(10);
        gridPane.setVgap(10);

        gridPane.add(firstOperandLabel, 0, 0);
        gridPane.add(firstOperandField, 1, 0);
        gridPane.add(secondOperandLabel, 0, 1);
        gridPane.add(secondOperandField, 1, 1);
        gridPane.add(resultLabel, 0, 2);
        gridPane.add(resultField, 1, 2);

        gridPane.add(addButton, 0, 3);
        gridPane.add(subtractButton, 1, 3);
        gridPane.add(clearButton, 2, 3);

        // Set up the stage
        Scene scene = new Scene(gridPane, 300, 200);
        primaryStage.setTitle("Simple Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Method to add operands
    private void addOperands() {
        double firstOperand = Double.parseDouble(firstOperandField.getText());
        double secondOperand = Double.parseDouble(secondOperandField.getText());
        double result = firstOperand + secondOperand;
        resultField.setText(String.valueOf(result));
    }

    // Method to subtract operands
    private void subtractOperands() {
        double firstOperand = Double.parseDouble(firstOperandField.getText());
        double secondOperand = Double.parseDouble(secondOperandField.getText());
        double result = firstOperand - secondOperand;
        resultField.setText(String.valueOf(result));
    }

    // Method to clear all fields
    private void clearFields() {
        firstOperandField.clear();
        secondOperandField.clear();
        resultField.clear();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
