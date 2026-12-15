package cesur.dam.autoplus;

import cesur.dam.autoplus.common.AppContext;
import cesur.dam.autoplus.common.SceneNavigator;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.time.LocalDate;

public class AppAutoPlus extends Application {

    @Override
    public void start(Stage stage) {

        stage.getIcons().add(new Image(AppAutoPlus.class.getResourceAsStream("img/logo.png")));
        SceneNavigator.setStage(stage);
        SceneNavigator.navigateToInjection("main-view.fxml", "Taller AutoPlus");
        stage.show();
    }
}
