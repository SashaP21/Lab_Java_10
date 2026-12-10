package figures;

import geometry2d.Circle;
import geometry2d.Figure;
import geometry2d.Rectangle;
import javafx.fxml.FXML;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;

public class FiguresController {

    @FXML
    private Pane canvas;

    private double dragX;
    private double dragY;

    @FXML
    private void initialize() {
        javafx.scene.shape.Rectangle clip = new javafx.scene.shape.Rectangle();
        clip.widthProperty().bind(canvas.widthProperty());
        clip.heightProperty().bind(canvas.heightProperty());
        canvas.setClip(clip);
    }

    @FXML
    private void onCircle() {
        double radius = 20 + Math.random() * 40;
        javafx.scene.shape.Circle view = new javafx.scene.shape.Circle(radius);
        draw(view, new Circle(radius), 2 * radius, 2 * radius);
    }

    @FXML
    private void onRectangle() {
        double width = 40 + Math.random() * 80;
        double height = 40 + Math.random() * 80;
        javafx.scene.shape.Rectangle view = new javafx.scene.shape.Rectangle(width, height);
        draw(view, new Rectangle(width, height), width, height);
    }

    private void draw(Shape view, Figure figure, double width, double height) {
        double x = width / 2 + Math.random() * Math.max(0, canvas.getWidth() - width);
        double y = height / 2 + Math.random() * Math.max(0, canvas.getHeight() - height);
        view.setTranslateX(x);
        view.setTranslateY(y);
        view.setFill(Color.color(Math.random(), Math.random(), Math.random()));
        view.setUserData(figure);
        setupMouseHandlers(view);
        canvas.getChildren().add(view);
    }

    private void setupMouseHandlers(Shape view) {
        view.setOnMousePressed(event -> {
            if (event.getButton() == MouseButton.PRIMARY) {
                view.toFront();
                dragX = event.getSceneX() - view.getTranslateX();
                dragY = event.getSceneY() - view.getTranslateY();
            } else if (event.getButton() == MouseButton.SECONDARY) {
                view.setFill(Color.color(Math.random(), Math.random(), Math.random()));
            }
        });
        view.setOnMouseDragged(event -> {
            if (event.isPrimaryButtonDown()) {
                view.setTranslateX(event.getSceneX() - dragX);
                view.setTranslateY(event.getSceneY() - dragY);
            }
        });
    }
}
