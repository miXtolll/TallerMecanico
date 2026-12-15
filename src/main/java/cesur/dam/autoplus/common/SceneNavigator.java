package cesur.dam.autoplus.common;

import cesur.dam.autoplus.AppAutoPlus;
import cesur.dam.autoplus.controllers.AltaController;
import cesur.dam.autoplus.controllers.FichaController;
import cesur.dam.autoplus.controllers.MainController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneNavigator {

    private static Stage stage;

    public static void setStage(Stage stage) {
        SceneNavigator.stage = stage;
    }

    public static void navigateToInjection(String fxml, String title) {
        FXMLLoader fxmlLoader = new FXMLLoader(AppAutoPlus.class.getResource("views/" + fxml));

        fxmlLoader.setControllerFactory(type -> {
            switch (fxml) {
                case "main-view.fxml":  return new MainController();
                case "alta-view.fxml":  return new AltaController();
                case "ficha-view.fxml": return new FichaController();
            }
            throw new IllegalArgumentException("Vista no soportada: " + fxml);
        });

        try {
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle(title);
            stage.setScene(scene);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
