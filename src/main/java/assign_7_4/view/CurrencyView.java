package assign_7_4.view;

import assign_7_4.entity.Currency;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class CurrencyView {

    private VBox root;

    private TextField amountField;
    private ComboBox<Currency> fromCurrency;
    private ComboBox<Currency> toCurrency;
    private Label resultLabel;

    private Button convertButton;
    private Button addCurrencyButton;

    public CurrencyView() {
        root = new VBox(10);
        root.setPadding(new Insets(20));

        amountField = new TextField();
        amountField.setPromptText("Amount");

        fromCurrency = new ComboBox<>();
        toCurrency = new ComboBox<>();

        resultLabel = new Label("Result:");

        convertButton = new Button("Convert");
        addCurrencyButton = new Button("Add currency");

        root.getChildren().addAll(
                new Label("Amount:"),
                amountField,
                new Label("From:"),
                fromCurrency,
                new Label("To:"),
                toCurrency,
                convertButton,
                resultLabel,
                addCurrencyButton
        );
    }

    public Parent getRoot() {
        return root;
    }

    public TextField getAmountField() {
        return amountField;
    }

    public ComboBox<Currency> getFromCurrency() {
        return fromCurrency;
    }

    public ComboBox<Currency> getToCurrency() {
        return toCurrency;
    }

    public Label getResultLabel() {
        return resultLabel;
    }

    public Button getConvertButton() {
        return convertButton;
    }

    public Button getAddCurrencyButton() {
        return addCurrencyButton;
    }
}