package cesur.dam.autoplus.controllers;

import cesur.dam.autoplus.common.AppContext;
import cesur.dam.autoplus.common.SceneNavigator;
import cesur.dam.autoplus.models.Reparacion;
import cesur.dam.autoplus.models.Vehiculo;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class FichaController implements Initializable {

    @FXML
    private Label lblMatricula;
    @FXML
    private Label lblTipo;
    @FXML
    private Label lblFecha;
    @FXML
    private Label lblPropietario;
    @FXML
    private Label lblTelefono;
    @FXML
    private TableView<Reparacion> tableReparaciones;
    @FXML
    private TableColumn<Reparacion, String> cFecha;
    @FXML
    private TableColumn<Reparacion, String> cMotivo;
    @FXML
    private TableColumn<Reparacion, String> cImporte;
    @FXML
    private DatePicker dpFecha;
    @FXML
    private TextField txtMotivo;
    @FXML
    private TextField txtImporte;
    @FXML
    private Label lblNumReparaciones;
    @FXML
    private Label lblTotal;

    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Vehiculo vehiculo;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        vehiculo = (Vehiculo) AppContext.getInstance().get("vehiculo");

        lblMatricula.setText(vehiculo.getMatricula());
        lblTipo.setText(vehiculo.getTipo());
        lblFecha.setText(vehiculo.getFechaMatriculacion() == null ? "--" : vehiculo.getFechaMatriculacion().format(FECHA));
        lblPropietario.setText(vehiculo.getPropietario());
        lblTelefono.setText(vehiculo.getTelefono().isBlank() ? "--" : vehiculo.getTelefono());

        cFecha.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getFecha().format(FECHA)));
        cMotivo.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getMotivo()));
        cImporte.setCellValueFactory(row -> new SimpleStringProperty(String.format("%.2f €", row.getValue().getImporte())));
        vehiculo.getReparaciones().forEach(reparacion -> tableReparaciones.getItems().add(reparacion));

        dpFecha.setValue(LocalDate.now());
        actualizarTotales();
    }

    @FXML
    public void guardarReparacion(ActionEvent actionEvent) {
        String motivo = txtMotivo.getText().trim();
        LocalDate fecha = dpFecha.getValue();

        double importe;
        try {
            importe = Double.parseDouble(txtImporte.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            importe = 0;
        }

        if (motivo.isBlank() || fecha == null || importe <= 0) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Indica la fecha, el motivo y un importe mayor que 0");
            alert.showAndWait();
            return;
        }

        Reparacion reparacion = new Reparacion(fecha, motivo, importe);
        vehiculo.getReparaciones().add(reparacion);
        tableReparaciones.getItems().add(reparacion);

        txtMotivo.clear();
        txtImporte.clear();
        dpFecha.setValue(LocalDate.now());
        actualizarTotales();
    }

    private void actualizarTotales() {
        double total = 0;
        for (Reparacion reparacion : vehiculo.getReparaciones()) {
            total += reparacion.getImporte();
        }
        lblNumReparaciones.setText(String.valueOf(vehiculo.getReparaciones().size()));
        lblTotal.setText(String.format("%.2f €", total));
    }

    @FXML
    public void volver(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("main-view.fxml", "Taller AutoPlus");
    }
}
