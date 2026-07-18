package com.tareas.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;

public class VeterinariaController {

    @FXML
    private TextField txtNombreMascota;

    @FXML
    private ComboBox<String> comboTipoMascota;

    @FXML
    private TextField txtRaza;

    @FXML
    private TextField txtEdad;

    @FXML
    private TextField txtNombreDueno;

    @FXML
    private TextArea txtMotivoVisita;

    @FXML
    public void initialize() {
        comboTipoMascota.getItems().addAll("Perro", "Gato", "Ave", "Conejo", "Hamster", "Otro");
    }

    @FXML
    void handleRegistrar(ActionEvent event) {
        String nombre = txtNombreMascota.getText();
        String tipo = comboTipoMascota.getValue();
        String raza = txtRaza.getText();
        String edad = txtEdad.getText();
        String dueno = txtNombreDueno.getText();
        String motivo = txtMotivoVisita.getText();

        if (nombre.isEmpty() || tipo == null || raza.isEmpty() || edad.isEmpty() || dueno.isEmpty() || motivo.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Campos incompletos");
            alert.setHeaderText(null);
            alert.setContentText("Por favor complete todos los campos antes de registrar.");
            alert.showAndWait();
            return;
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Registro Exitoso");
        alert.setHeaderText(null);
        alert.setContentText("La visita del paciente " + nombre + " fue registrada correctamente.");
        alert.showAndWait();
    }

    @FXML
    void handleLimpiar(ActionEvent event) {
        txtNombreMascota.clear();
        comboTipoMascota.setValue(null);
        txtRaza.clear();
        txtEdad.clear();
        txtNombreDueno.clear();
        txtMotivoVisita.clear();
    }
}
