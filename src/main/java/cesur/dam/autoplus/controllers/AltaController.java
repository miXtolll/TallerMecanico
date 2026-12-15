package cesur.dam.autoplus.controllers;

import cesur.dam.autoplus.common.AppContext;
import cesur.dam.autoplus.common.SceneNavigator;
import cesur.dam.autoplus.models.Vehiculo;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class AltaController implements Initializable {

    @FXML
    private TextField txtMatricula;
    @FXML
    private ChoiceBox<String> choiceTipo;
    @FXML
    private DatePicker dpFecha;
    @FXML
    private TextField txtPropietario;
    @FXML
    private TextField txtTelefono;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        choiceTipo.getItems().add("Turismo");
        choiceTipo.getItems().add("Furgoneta");
        choiceTipo.getItems().add("Moto");
        choiceTipo.getSelectionModel().selectFirst();

        dpFecha.setValue(LocalDate.now());

        txtTelefono.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                txtTelefono.setText(oldValue);
            }
        });
    }

    @FXML
    public void guardar(ActionEvent actionEvent) {
        String matricula = txtMatricula.getText().trim().toUpperCase();
        String propietario = txtPropietario.getText().trim();

        if (matricula.isBlank() || propietario.isBlank()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("La matrícula y el propietario son obligatorios");
            alert.showAndWait();
            return;
        }

        ObservableList<Vehiculo> vehiculos = (ObservableList<Vehiculo>) AppContext.getInstance().get("vehiculos");

        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.getMatricula().equals(matricula)) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setContentText("Ya existe un vehículo con la matrícula " + matricula);
                alert.showAndWait();
                return;
            }
        }

        vehiculos.add(new Vehiculo(matricula, choiceTipo.getValue(), dpFecha.getValue(), propietario, txtTelefono.getText()));
        SceneNavigator.navigateToInjection("main-view.fxml", "Taller AutoPlus");
    }

    @FXML
    public void volver(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("main-view.fxml", "Taller AutoPlus");
    }
}
