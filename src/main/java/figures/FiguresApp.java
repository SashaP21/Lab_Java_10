package figures;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class FiguresApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/figures/figures.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setScene(scene);
        stage.setTitle("Геометрические фигуры");
        stage.setMinWidth(600);
        stage.setMinHeight(430);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
