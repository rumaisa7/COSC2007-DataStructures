package sheridan.bagelshop ;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BagelShopApp extends Application {

    private ToggleGroup bagelToggleGroup = new ToggleGroup();
    private ToggleGroup coffeeToggleGroup = new ToggleGroup();
    private CheckBox chkCreamCheese, chkButter, chkBlueberry, chkRaspberry, chkPeach;
    private TextField subtotalField, taxField, totalField;

    private final double TAX_RATE = 0.13;

    public void start(Stage primaryStage) {
        BorderPane mainLayout = new BorderPane();
        VBox contentLayout = new VBox(10);
        contentLayout.setPadding(new Insets(15));
        contentLayout.setStyle("-fx-background-color: red;");

        MenuBar menuBar = createMenuBar();
        mainLayout.setTop(menuBar);

        HBox sectionsLayout = new HBox(20);
        sectionsLayout.getChildren().addAll(createBagelSection(), createCoffeeSection());

        VBox toppingsAndPrice = new VBox(10);
        toppingsAndPrice.getChildren().addAll(createToppingsSection(), createPriceSummarySection());

        contentLayout.getChildren().addAll(sectionsLayout, toppingsAndPrice, createButtonSection());
        mainLayout.setCenter(contentLayout);

        Scene scene = new Scene(mainLayout, 600, 500);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Sheridan Bagel Shop");
        primaryStage.show();
    }

    private MenuBar createMenuBar() {
        MenuBar menuBar = new MenuBar();

        Menu menuOptions = new Menu("Options");

        MenuItem calculateTotal = new MenuItem("Calculate Total");
        calculateTotal.setOnAction(event -> calculateTotal());

        MenuItem resetForm = new MenuItem("Reset Form");
        resetForm.setOnAction(event -> resetForm());

        MenuItem exitSystem = new MenuItem("Exit System");
        exitSystem.setOnAction(event -> System.exit(0));

        menuOptions.getItems().addAll(calculateTotal, resetForm, exitSystem);
        menuBar.getMenus().add(menuOptions);

        return menuBar;
    }

    private VBox createBagelSection() {
        VBox bagelBox = new VBox(10);
        bagelBox.setPadding(new Insets(10));
        bagelBox.setStyle("-fx-border-color: black; -fx-background-color: white;");

        Label bagelLabel = new Label("Pick a Bagel:");
        RadioButton radNone = new RadioButton("None");
        RadioButton radWhite = new RadioButton("White ($1.25)");
        RadioButton radWheat = new RadioButton("Whole Wheat ($1.50)");

        radNone.setToggleGroup(bagelToggleGroup);
        radWhite.setToggleGroup(bagelToggleGroup);
        radWheat.setToggleGroup(bagelToggleGroup);

        bagelBox.getChildren().addAll(bagelLabel, radNone, radWhite, radWheat);
        return bagelBox;
    }

    private VBox createCoffeeSection() {
        VBox coffeeBox = new VBox(10);
        coffeeBox.setPadding(new Insets(10));
        coffeeBox.setStyle("-fx-border-color: black; -fx-background-color: white;");

        Label coffeeLabel = new Label("Want Coffee with That?");
        RadioButton radNone = new RadioButton("None");
        RadioButton radRegular = new RadioButton("Regular Coffee ($1.25)");
        RadioButton radCappuccino = new RadioButton("Cappuccino ($2.00)");
        RadioButton radCafeAuLait = new RadioButton("Café au Lait ($1.75)");

        radNone.setToggleGroup(coffeeToggleGroup);
        radRegular.setToggleGroup(coffeeToggleGroup);
        radCappuccino.setToggleGroup(coffeeToggleGroup);
        radCafeAuLait.setToggleGroup(coffeeToggleGroup);

        coffeeBox.getChildren().addAll(coffeeLabel, radNone, radRegular, radCappuccino, radCafeAuLait);
        return coffeeBox;
    }

    private VBox createToppingsSection() {
        VBox toppingsBox = new VBox(10);
        toppingsBox.setPadding(new Insets(10));
        toppingsBox.setStyle("-fx-border-color: black; -fx-background-color: white;");

        Label toppingsLabel = new Label("Pick Your Toppings:");
        chkCreamCheese = new CheckBox("Cream Cheese ($0.50)");
        chkButter = new CheckBox("Butter ($0.25)");
        chkBlueberry = new CheckBox("Blueberry Jam ($0.75)");
        chkRaspberry = new CheckBox("Raspberry Jam ($0.75)");
        chkPeach = new CheckBox("Peach Jelly ($0.75)");

        toppingsBox.getChildren().addAll(toppingsLabel, chkCreamCheese, chkButter, chkBlueberry, chkRaspberry, chkPeach);
        return toppingsBox;
    }

    private VBox createPriceSummarySection() {
        VBox priceBox = new VBox(10);
        priceBox.setPadding(new Insets(10));
        priceBox.setStyle("-fx-border-color: black; -fx-background-color: white;");

        Label subtotalLabel = new Label("Subtotal:");
        subtotalField = new TextField("$0.00");
        subtotalField.setEditable(false);

        Label taxLabel = new Label("Sales Tax (13%):");
        taxField = new TextField("$0.00");
        taxField.setEditable(false);

        Label totalLabel = new Label("Total Sale:");
        totalField = new TextField("$0.00");
        totalField.setEditable(false);

        priceBox.getChildren().addAll(subtotalLabel, subtotalField, taxLabel, taxField, totalLabel, totalField);
        return priceBox;
    }

    private HBox createButtonSection() {
        HBox buttonBox = new HBox(10);
        buttonBox.setPadding(new Insets(10));
        buttonBox.setStyle("-fx-border-color: black; -fx-background-color: white;");

        Button btnCalculate = new Button("Calculate Total");
        btnCalculate.setOnAction(event -> calculateTotal());

        Button btnReset = new Button("Reset Form");
        btnReset.setOnAction(event -> resetForm());

        Button btnPrintFile = new Button("Print Receipt File");
        btnPrintFile.setOnAction(event -> printReceiptFile());

        Button btnPrintPrinter = new Button("Print Receipt Printer");
        btnPrintPrinter.setOnAction(event -> printReceiptPrinter());

        Button btnExit = new Button("Exit System");
        btnExit.setOnAction(event -> System.exit(0));

        buttonBox.getChildren().addAll(btnCalculate, btnReset, btnPrintFile, btnPrintPrinter, btnExit);
        return buttonBox;
    }

    private void calculateTotal() {
        double subtotal = 0, tax, total;

        if (bagelToggleGroup.getSelectedToggle() != null) {
            String bagel = ((RadioButton) bagelToggleGroup.getSelectedToggle()).getText();
            if (bagel.contains("White")) subtotal += 1.25;
            else if (bagel.contains("Whole Wheat")) subtotal += 1.50;
        }

        if (coffeeToggleGroup.getSelectedToggle() != null) {
            String coffee = ((RadioButton) coffeeToggleGroup.getSelectedToggle()).getText();
            if (coffee.contains("Regular Coffee")) subtotal += 1.25;
            else if (coffee.contains("Cappuccino")) subtotal += 2.00;
            else if (coffee.contains("Café au Lait")) subtotal += 1.75;
        }

        if (chkCreamCheese.isSelected()) subtotal += 0.50;
        if (chkButter.isSelected()) subtotal += 0.25;
        if (chkBlueberry.isSelected()) subtotal += 0.75;
        if (chkRaspberry.isSelected()) subtotal += 0.75;
        if (chkPeach.isSelected()) subtotal += 0.75;

        tax = subtotal * TAX_RATE;
        total = subtotal + tax;

        subtotalField.setText(String.format("$%.2f", subtotal));
        taxField.setText(String.format("$%.2f", tax));
        totalField.setText(String.format("$%.2f", total));
    }

    private void resetForm() {
        bagelToggleGroup.getToggles().forEach(toggle -> ((RadioButton) toggle).setSelected(false));
        coffeeToggleGroup.getToggles().forEach(toggle -> ((RadioButton) toggle).setSelected(false));
        chkCreamCheese.setSelected(false);
        chkButter.setSelected(false);
        chkBlueberry.setSelected(false);
        chkRaspberry.setSelected(false);
        chkPeach.setSelected(false);
        subtotalField.setText("$0.00");
        taxField.setText("$0.00");
        totalField.setText("$0.00");
    }

    private void printReceiptFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("receipt.txt"))) {
            if (bagelToggleGroup.getSelectedToggle() != null) {
                writer.write("Bagel: " + ((RadioButton) bagelToggleGroup.getSelectedToggle()).getText() + "\n");
            } else {
                writer.write("Bagel: None\n");
            }

            if (coffeeToggleGroup.getSelectedToggle() != null) {
                writer.write("Coffee: " + ((RadioButton) coffeeToggleGroup.getSelectedToggle()).getText() + "\n");
            } else {
                writer.write("Coffee: None\n");
            }

            writer.write("Toppings:\n");
            if (chkCreamCheese.isSelected()) writer.write(" - Cream Cheese ($0.50)\n");
            if (chkButter.isSelected()) writer.write(" - Butter ($0.25)\n");
            if (chkBlueberry.isSelected()) writer.write(" - Blueberry Jam ($0.75)\n");
            if (chkRaspberry.isSelected()) writer.write(" - Raspberry Jam ($0.75)\n");
            if (chkPeach.isSelected()) writer.write(" - Peach Jelly ($0.75)\n");

            writer.write("\nPrice Summary:\n");
            writer.write("Subtotal: " + subtotalField.getText() + "\n");
            writer.write("Sales Tax (13%): " + taxField.getText() + "\n");
            writer.write("Total: " + totalField.getText() + "\n");

            System.out.println("Receipt saved to receipt.txt");
        } catch (IOException e) {
            System.err.println("Error saving receipt: " + e.getMessage());
        }
    }

    private void printReceiptPrinter() {
        System.out.println("Receipt sent to printer!");
    }

    public static void main(String[] args) {
        launch(args);
    }
}

