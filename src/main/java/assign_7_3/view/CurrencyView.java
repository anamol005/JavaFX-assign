package assign_7_3.view;

import assign_7_3.controller.CurrencyController;
import assign_7_3.entity.Currency;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CurrencyView extends Application {

    private CurrencyController controller = new CurrencyController();
    private ComboBox<Currency> from = new ComboBox<>();
    private ComboBox<Currency> to = new ComboBox<>();
    private Label message = new Label();

    public void start(Stage stage) {
        TextField amount = new TextField();
        amount.setPromptText("Enter amount");

        Button convert = new Button("Convert");
        Button add = new Button("Add Currency");

        try {
            updateCurrencies();
        } catch (Exception e) {
            message.setText("Database connection failed.");
        }

        convert.setOnAction(e -> {
            try {
                double num = Double.parseDouble(amount.getText());
                double result = controller.convert(num, from.getValue(), to.getValue());
                message.setText(String.format("%.2f", result));
            } catch (NumberFormatException ex) {
                message.setText("Enter a valid amount.");
            } catch (Exception ex) {
                message.setText("Conversion failed.");
            }
        });

        add.setOnAction(e -> addCurrencyWindow());

        VBox root = new VBox(10);
        root.getChildren().addAll(
                new Label("Currency Converter"),
                amount, from, to, convert, add, message
        );

        root.setStyle("-fx-padding: 20;");

        stage.setScene(new Scene(root, 350, 300));
        stage.setTitle("Currency Converter");
        stage.show();
    }

    private void updateCurrencies() {
        from.getItems().setAll(controller.getCurrencies());
        to.getItems().setAll(controller.getCurrencies());
    }

    private void addCurrencyWindow() {
        Stage newStage = new Stage();

        TextField abbreviation = new TextField();
        abbreviation.setPromptText("Abbreviation");

        TextField name = new TextField();
        name.setPromptText("Currency name");

        TextField rate = new TextField();
        rate.setPromptText("Exchange rate");

        Label error = new Label();
        Button save = new Button("Save");

        save.setOnAction(e -> {
            try {
                controller.addCurrency(
                        abbreviation.getText(),
                        name.getText(),
                        Double.parseDouble(rate.getText())
                );
                newStage.close();
            } catch (NumberFormatException ex) {
                error.setText("Enter a valid rate.");
            } catch (Exception ex) {
                error.setText("Could not add currency.");
                ex.printStackTrace();
            }
        });

        VBox root = new VBox(10);
        root.getChildren().addAll(
                abbreviation, name, rate, save, error
        );
        root.setStyle("-fx-padding: 20;");

        newStage.setScene(new Scene(root, 300, 250));
        newStage.setTitle("Add Currency");
        newStage.showAndWait();

        try {
            updateCurrencies();
        } catch (Exception e) {
            message.setText("Database connection failed.");
        }
    }
}
