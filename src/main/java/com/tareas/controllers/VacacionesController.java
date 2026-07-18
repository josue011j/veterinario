package com.tareas.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;

public class VacacionesController {

    @FXML
    private TextField txtNombreEmpleado;

    @FXML
    private TextField txtDepartamento;

    @FXML
    private DatePicker dateFechaInicio;

    @FXML
    private DatePicker dateFechaFin;

    @FXML
    private TextField txtDias;

    @FXML
    private TextArea txtMotivo;

    @FXML
    void handleRegistrar(ActionEvent event) {
        String nombre = txtNombreEmpleado.getText();
        String depto = txtDepartamento.getText();

        if (nombre.isEmpty() || depto.isEmpty() || dateFechaInicio.getValue() == null
                || dateFechaFin.getValue() == null || txtDias.getText().isEmpty() || txtMotivo.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Campos incompletos");
            alert.setHeaderText(null);
            alert.setContentText("Por favor complete todos los campos antes de registrar.");
            alert.showAndWait();
            return;
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Solicitud Registrada");
        alert.setHeaderText(null);
        alert.setContentText("La solicitud de vacaciones de " + nombre + " fue registrada correctamente.");
        alert.showAndWait();
    }

    @FXML
    void handleLimpiar(ActionEvent event) {
        txtNombreEmpleado.clear();
        txtDepartamento.clear();
        dateFechaInicio.setValue(null);
        dateFechaFin.setValue(null);
        txtDias.clear();
        txtMotivo.clear();
    }
}
