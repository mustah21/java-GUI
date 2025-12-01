package java6_3.View;

import java6_3.Controller.PetController;
import java6_3.Model.PetModel;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


public class PetView extends Application {
    private double imageX = 0;
    private double imageY = 0;
    private static final double SIZE = 200;
    private GraphicsContext gc;
    private PetController controller;
    Image image;
    private PetModel model;

    @Override
    public void start(Stage stage) {
        PetModel model = new PetModel();
        controller = new PetController(this, model);
        Canvas canvas = new Canvas(SIZE, SIZE);

        image = new Image("https://place.dog/100/100");
        gc = canvas.getGraphicsContext2D();
        gc.drawImage(image, imageX, imageY);
        canvas.setOnMouseMoved(event -> {
            controller.handleMove(event.getX(), event.getY(), getWidth(), getHeight());
        });

        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, SIZE, SIZE);
        stage.setTitle("Mouse Pet demo");
        stage.setScene(scene);
        stage.show();
    }

    public double getWidth() {
       return image.getWidth();
    }
    public double getHeight() {
        return image.getHeight();
    }

    public void redraw(double petX, double petY) {
        gc.clearRect(0, 0, SIZE, SIZE);
        imageX = petX;
        imageY = petY; //idk
        gc.drawImage(image, petX, petY);
    }

}