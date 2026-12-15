package cesur.dam.autoplus.controllers;

import cesur.dam.autoplus.common.AppContext;
import cesur.dam.autoplus.common.SceneNavigator;
import cesur.dam.autoplus.models.Reparacion;
import cesur.dam.autoplus.models.Vehiculo;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML
    private TableView<Vehiculo> table;
    @FXML
    private TableColumn<Vehiculo, String> cMatricula;
    @FXML
    private TableColumn<Vehiculo, String> cTipo;
    @FXML
    private TableColumn<Vehiculo, String> cPropietario;
    @FXML
    private TextField txtBuscar;
    @FXML
    private ChoiceBox<String> choiceTipo;
    @FXML
    private Button btnEliminar;
    @FXML
    private Label lblResumen;
    @FXML
    private Button btnFicha;

    private static final String TODOS = "Todos los tipos";
    private ObservableList<Vehiculo> vehiculos;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cMatricula.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getMatricula()));
        cTipo.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getTipo()));
        cPropietario.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getPropietario()));

        vehiculos = (ObservableList<Vehiculo>) AppContext.getInstance().get("vehiculos");
        vehiculos.forEach(vehiculo -> table.getItems().add(vehiculo));

        choiceTipo.getItems().add(TODOS);
        choiceTipo.getItems().add("Turismo");
        choiceTipo.getItems().add("Furgoneta");
        choiceTipo.getItems().add("Moto");
        choiceTipo.getSelectionModel().selectFirst();

        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> filtrar());
        choiceTipo.valueProperty().addListener((observable, oldValue, newValue) -> filtrar());

        btnEliminar.setDisable(true);
        btnFicha.setDisable(true);
        table.getSelectionModel().selectedItemProperty().addListener((observable, oldSelection, newSelection) -> {
            btnEliminar.setDisable(newSelection == null);
            btnFicha.setDisable(newSelection == null);
        });
        table.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                abrirFicha(null);
            }
        });

        actualizarResumen();
    }

    private void filtrar() {
        String texto = txtBuscar.getText().replace(" ", "").toLowerCase();
        String tipo = choiceTipo.getValue();

        table.getItems().clear();
        for (Vehiculo vehiculo : vehiculos) {
            boolean coincideMatricula = vehiculo.getMatricula().replace(" ", "").toLowerCase().contains(texto);
            boolean coincideTipo = tipo.equals(TODOS) || vehiculo.getTipo().equals(tipo);
            if (coincideMatricula && coincideTipo) {
                table.getItems().add(vehiculo);
            }
        }
    }

    @FXML
    public void eliminar(ActionEvent actionEvent) {
        Vehiculo seleccionado = table.getSelectionModel().getSelectedItem();

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("Baja de vehículo");
        alert.setContentText("¿Quieres eliminar el vehículo " + seleccionado.getMatricula() + " y sus reparaciones?");

        if (alert.showAndWait().get() == ButtonType.OK) {
            vehiculos.remove(seleccionado);
            filtrar();
            actualizarResumen();
        }
    }

    private void actualizarResumen() {
        double facturado = 0;
        for (Vehiculo vehiculo : vehiculos) {
            for (Reparacion reparacion : vehiculo.getReparaciones()) {
                facturado += reparacion.getImporte();
            }
        }

        lblResumen.setText("Turismos: " + contar("Turismo")
                + "    Furgonetas: " + contar("Furgoneta")
                + "    Motos: " + contar("Moto")
                + "\nTotal de vehículos: " + vehiculos.size()
                + "\nTotal facturado: " + String.format("%.2f €", facturado));
    }

    private int contar(String tipo) {
        int total = 0;
        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.getTipo().equals(tipo)) {
                total++;
            }
        }
        return total;
    }

    @FXML
    public void nuevoVehiculo(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("alta-view.fxml", "Nuevo vehículo");
    }

    @FXML
    public void abrirFicha(ActionEvent actionEvent) {
        Vehiculo seleccionado = table.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            return;
        }
        AppContext.getInstance().put("vehiculo", seleccionado);
        SceneNavigator.navigateToInjection("ficha-view.fxml", "Ficha del vehículo");
    }
}
