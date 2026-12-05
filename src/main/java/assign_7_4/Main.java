package assign_7_4;

import assign_7_4.controller.CurrencyController;
import assign_7_4.datasource.MariaDbJpaConnection;
import assign_7_4.view.CurrencyView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        CurrencyView view = new CurrencyView();
        new CurrencyController(view);

        Scene scene = new Scene(view.getRoot(), 350, 400);

        stage.setTitle("Currency Converter");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() {
        MariaDbJpaConnection.getInstance().close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}