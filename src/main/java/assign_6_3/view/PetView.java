package assign_6_3.view;

import assign_6_3.controller.PetController;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class PetView extends Application {
    private PetController controller;
    private GraphicsContext gc;
    private Image petImage;
    private double mouseX;
    private double mouseY;
    private boolean moving = false;

    public void start(Stage stage) {
        controller = new PetController();

        Canvas canvas = new Canvas(500, 400);
        gc = canvas.getGraphicsContext2D();

        petImage = new Image(getClass().getResourceAsStream("/pet.png"));

        canvas.setOnMouseMoved(event -> {
            mouseX = event.getX();
            mouseY = event.getY();
            moving = true;
        });

        canvas.setOnMouseExited(event -> moving = false);

        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, 500, 400);

        stage.setTitle("Virtual Pet");
        stage.setScene(scene);
        stage.show();

        drawPet();

        Thread thread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    break;
                }

                Platform.runLater(() -> {
                    if (moving) {
                        controller.movePet(mouseX, mouseY);
                        drawPet();
                    }
                });
            }
        });

        thread.setDaemon(true);
        thread.start();
    }

    private void drawPet() {
        gc.clearRect(0, 0, 500, 400);
        gc.drawImage(petImage,
                controller.getX() - 25,
                controller.getY() - 25, 50, 50);
    }
}
