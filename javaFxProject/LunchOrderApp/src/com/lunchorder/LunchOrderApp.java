package com.lunchorder;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LunchOrderApp extends Application {
    
    public void start(Stage primaryStage) {
      
        ComboBox<String> lunchMenu = new ComboBox<>();
        lunchMenu.getItems().addAll("Hot Dog", "Sandwich", "Hamburger");
        lunchMenu.setPromptText("Select Lunch Item");

        TextArea outputArea = new TextArea();
        outputArea.setEditable(false);

        ToggleGroup drinksGroup = new ToggleGroup();
        RadioButton rbCoffee = new RadioButton("Coffee");
        RadioButton rbTea = new RadioButton("Tea");
        RadioButton rbPop = new RadioButton("Pop");
        rbCoffee.setToggleGroup(drinksGroup);
        rbTea.setToggleGroup(drinksGroup);
        rbPop.setToggleGroup(drinksGroup);

        Button submitButton = new Button("Submit");

        // Layout components
        BorderPane borderPane = new BorderPane();
        borderPane.setTop(lunchMenu);
        BorderPane.setMargin(lunchMenu, new Insets(10));

        VBox radioButtonBox = new VBox(10, rbCoffee, rbTea, rbPop);
        radioButtonBox.setPadding(new Insets(10));
        borderPane.setLeft(radioButtonBox);

        borderPane.setCenter(outputArea);
        BorderPane.setMargin(outputArea, new Insets(10));

        borderPane.setBottom(submitButton);
        BorderPane.setMargin(submitButton, new Insets(10));

        // Submit button action
        submitButton.setOnAction(e -> {
            String lunchItem = lunchMenu.getValue();
            RadioButton selectedDrink = (RadioButton) drinksGroup.getSelectedToggle();

            if (lunchItem == null || selectedDrink == null) {
                outputArea.setText("Please select both a lunch item and a drink.");
                return;
            }

            double lunchPrice = getLunchPrice(lunchItem);
            double drinkPrice = getDrinkPrice(selectedDrink.getText());
            double totalPrice = lunchPrice + drinkPrice;

            outputArea.setText(String.format("Order Summary:\nLunch: %s ($%.2f)\nDrink: %s ($%.2f)\nTotal: $%.2f",
                    lunchItem, lunchPrice, selectedDrink.getText(), drinkPrice, totalPrice));
        });

        // Create and set the scene
        Scene scene = new Scene(borderPane, 400, 300);
        primaryStage.setTitle("Lunch Order App");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private double getLunchPrice(String lunchItem) {
        switch (lunchItem) {
            case "Hot Dog":
                return 4.50;
            case "Sandwich":
                return 5.75;
            case "Hamburger":
                return 6.00;
            default:
                return 0.0;
        }
    }

    private double getDrinkPrice(String drink) {
        switch (drink) {
            case "Coffee":
                return 1.00;
            case "Tea":
                return 2.00;
            case "Pop":
                return 2.50;
            default:
                return 0.0;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
