package cesur.dam.autoplus;

import cesur.dam.autoplus.common.AppContext;
import cesur.dam.autoplus.common.SceneNavigator;
import cesur.dam.autoplus.models.Reparacion;
import cesur.dam.autoplus.models.Vehiculo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.time.LocalDate;

public class AppAutoPlus extends Application {

    @Override
    public void start(Stage stage) {
        ObservableList<Vehiculo> vehiculos = FXCollections.observableArrayList();

        Vehiculo v1 = new Vehiculo("4821 KLM", "Turismo", LocalDate.of(2015, 3, 14), "Marta Ruiz", "600123456");
        v1.getReparaciones().add(new Reparacion(LocalDate.of(2022, 5, 10), "Cambio de aceite y filtros", 85.50));
        v1.getReparaciones().add(new Reparacion(LocalDate.of(2023, 9, 21), "Pastillas de freno", 140.00));
        vehiculos.add(v1);

        Vehiculo v2 = new Vehiculo("7310 HTR", "Turismo", LocalDate.of(2019, 7, 2), "Pedro Gil", "611223344");
        v2.getReparaciones().add(new Reparacion(LocalDate.of(2024, 2, 12), "Revisión anual", 120.00));
        vehiculos.add(v2);

        Vehiculo v3 = new Vehiculo("2095 BCD", "Furgoneta", LocalDate.of(2012, 11, 23), "Transportes Sol S.L.", "952334455");
        v3.getReparaciones().add(new Reparacion(LocalDate.of(2021, 6, 18), "Correa de distribución", 310.00));
        v3.getReparaciones().add(new Reparacion(LocalDate.of(2022, 11, 4), "Embrague", 640.00));
        v3.getReparaciones().add(new Reparacion(LocalDate.of(2024, 3, 30), "Cambio de neumáticos", 420.00));
        vehiculos.add(v3);

        vehiculos.add(new Vehiculo("5568 FGH", "Furgoneta", LocalDate.of(2018, 1, 9), "Carmen Ortega", "622889900"));

        Vehiculo v5 = new Vehiculo("9034 JNP", "Moto", LocalDate.of(2020, 4, 27), "Luis Moreno", "633445566");
        v5.getReparaciones().add(new Reparacion(LocalDate.of(2023, 5, 15), "Cambio de cadena y piñones", 95.00));
        vehiculos.add(v5);

        vehiculos.add(new Vehiculo("1187 RWZ", "Moto", LocalDate.of(2016, 8, 19), "Ana Beltrán", "644556677"));

        Vehiculo v7 = new Vehiculo("3746 MCT", "Turismo", LocalDate.of(2008, 10, 5), "Javier Campos", "655667788");
        v7.getReparaciones().add(new Reparacion(LocalDate.of(2020, 1, 20), "Fallo de motor", 1500.00));
        vehiculos.add(v7);

        AppContext.getInstance().put("vehiculos", vehiculos);

        stage.getIcons().add(new Image(AppAutoPlus.class.getResourceAsStream("img/logo.png")));
        SceneNavigator.setStage(stage);
        SceneNavigator.navigateToInjection("main-view.fxml", "Taller AutoPlus");
        stage.show();
    }
}
