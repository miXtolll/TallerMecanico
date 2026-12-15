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

    private ObservableList<Vehiculo> vehiculos;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cMatricula.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getMatricula()));
        cTipo.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getTipo()));
        cPropietario.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getPropietario()));

        vehiculos = (ObservableList<Vehiculo>) AppContext.getInstance().get("vehiculos");
        vehiculos.forEach(vehiculo -> table.getItems().add(vehiculo));



    }





}
