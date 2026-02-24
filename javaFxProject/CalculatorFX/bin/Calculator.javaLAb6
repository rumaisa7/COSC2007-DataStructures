import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Calculator extends Application {
    
    public void start(Stage primaryStage) {
        TextField tfNum1 = new TextField();
        TextField tfNum2 = new TextField();
        TextField tfResult = new TextField();
        tfResult.setEditable(false); // Make the result field read-only

        Button btnAdd = new Button("Add");
        Button btnSubtract = new Button("Subtract");
        Button btnClear = new Button("Clear");

        Label lblNum1 = new Label("Number 1:");
        Label lblNum2 = new Label("Number 2:");
        Label lblResult = new Label("Result:");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(lblNum1, 0, 0);
        grid.add(tfNum1, 1, 0);
        grid.add(lblNum2, 0, 1);
        grid.add(tfNum2, 1, 1);
        grid.add(lblResult, 0, 2);
        grid.add(tfResult, 1, 2);
        grid.add(btnAdd, 0, 3);
        grid.add(btnSubtract, 1, 3);
        grid.add(btnClear, 0, 4, 2, 1);

       btnAdd.setOnAction(e -> {
            try {
                double num1 = Double.parseDouble(tfNum1.getText());
                double num2 = Double.parseDouble(tfNum2.getText());
                tfResult.setText(String.valueOf(num1 + num2));
            } catch (NumberFormatException ex) {
                tfResult.setText("Invalid input");
            }
        });

        btnSubtract.setOnAction(e -> {
            try {
                double num1 = Double.parseDouble(tfNum1.getText());
                double num2 = Double.parseDouble(tfNum2.getText());
                tfResult.setText(String.valueOf(num1 - num2));
            } catch (NumberFormatException ex) {
                tfResult.setText("Invalid input");
            }
        });

        btnClear.setOnAction(e -> {
            tfNum1.clear();
            tfNum2.clear();
            tfResult.clear();
        });

        Scene scene = new Scene(grid, 300, 250);
        primaryStage.setTitle("Simple Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
