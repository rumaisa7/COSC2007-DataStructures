package BagelShopController;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class BagelShopController {
    // Bagel type RadioButtons
    @FXML private RadioButton radWhite, radWheat;

    // Coffee options RadioButtons
    @FXML private RadioButton radNoCoffee, radRegCoffee, radCappuccino, radCafeAuLait;

    // Topping CheckBoxes
    @FXML private CheckBox chkCreamCheese, chkButter, chkBlueberry, chkRaspberry, chkPeach;

    // Labels for Subtotal, Tax, and Total
    @FXML private Label lblSubtotal, lblTax, lblTotal;

    // ToggleGroups (to group RadioButtons)
    private final double TAX_RATE = 0.13; // 13% sales tax

    @FXML
    private void calculateTotal() {
        // Calculate bagel cost
        double bagelCost = 0;
        if (radWhite.isSelected()) bagelCost = 1.25;
        else if (radWheat.isSelected()) bagelCost = 1.50;

        // Calculate coffee cost
        double coffeeCost = 0;
        if (radRegCoffee.isSelected()) coffeeCost = 1.25;
        else if (radCappuccino.isSelected()) coffeeCost = 2.00;
        else if (radCafeAuLait.isSelected()) coffeeCost = 1.75;

        // Calculate toppings cost
        double toppingCost = 0;
        if (chkCreamCheese.isSelected()) toppingCost += 0.50;
        if (chkButter.isSelected()) toppingCost += 0.25;
        if (chkBlueberry.isSelected()) toppingCost += 0.75;
        if (chkRaspberry.isSelected()) toppingCost += 0.75;
        if (chkPeach.isSelected()) toppingCost += 0.75;

        // Calculate subtotal, tax, and total
        double subtotal = bagelCost + coffeeCost + toppingCost;
        double tax = subtotal * TAX_RATE;
        double total = subtotal + tax;

        // Display the results
        lblSubtotal.setText(String.format("$%.2f", subtotal));
        lblTax.setText(String.format("$%.2f", tax));
        lblTotal.setText(String.format("$%.2f", total));
    }

    @FXML
    private void resetForm() {
        // Reset RadioButtons
        radWhite.setSelected(false);
        radWheat.setSelected(false);
        radNoCoffee.setSelected(true);

        // Uncheck all CheckBoxes
        chkCreamCheese.setSelected(false);
        chkButter.setSelected(false);
        chkBlueberry.setSelected(false);
        chkRaspberry.setSelected(false);
        chkPeach.setSelected(false);

        // Reset Labels
        lblSubtotal.setText("$0.00");
        lblTax.setText("$0.00");
        lblTotal.setText("$0.00");
    }

    @FXML
    private void exitApplication() {
        // Exit the application
        System.exit(0);
    }
}
