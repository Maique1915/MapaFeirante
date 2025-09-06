package com.example.controller.feirantes;

import java.util.function.Consumer;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.model.Feirante;
import com.example.service.FeiranteService;
import com.example.utils.MaskUtil;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class AddFeiranteController {

    @FXML
    private TextField nomeField;
    @FXML
    private TextField cgmField;
    @FXML
    private TextField contatoField;
    @FXML
    private TextField donoNumeroField;

    @FXML
    private Label titleLabel;

    private FeiranteService feiranteService = new FeiranteService();
    private Runnable closeHandler;
    private Consumer<Feirante> saveHandler;

    private boolean isUpdatingField = false; // Flag to prevent infinite loop

    @FXML
    private void initialize() {
        titleLabel.setText("Adicionar Feirante");

        // Apply masks using listeners
        nomeField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (isUpdatingField) return;
            String formattedValue = MaskUtil.formatUppercase(newValue);
            if (!newValue.equals(formattedValue)) {
                isUpdatingField = true;
                nomeField.setText(formattedValue);
                isUpdatingField = false;
            }
        });

        cgmField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (isUpdatingField) return;
            String formattedValue = MaskUtil.formatCgm(newValue);
            if (!newValue.equals(formattedValue)) {
                isUpdatingField = true;
                cgmField.setText(formattedValue);
                isUpdatingField = false;
            }
        });

        contatoField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (isUpdatingField) return;
            String formattedValue = MaskUtil.formatPhone(newValue);
            if (!newValue.equals(formattedValue)) {
                isUpdatingField = true;
                contatoField.setText(formattedValue);
                isUpdatingField = false;
            }
        });

        donoNumeroField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (isUpdatingField) return;
            String formattedValue = MaskUtil.formatUppercase(newValue);
            if (newValue != null && !newValue.equals(formattedValue)) {
                isUpdatingField = true;
                donoNumeroField.setText(formattedValue);
                isUpdatingField = false;
            }
        });
    }

    @FXML
    private void handleSalvar() {
        try {
            Feirante newFeirante = new Feirante(); // Usar construtor padrão
            newFeirante.setCgm(Long.parseLong(cgmField.getText()));
            newFeirante.setNome(nomeField.getText());
            newFeirante.setContato(contatoField.getText());
            newFeirante.setDonoNumero(donoNumeroField.getText());

            feiranteService.addFeirante(newFeirante);
            RootController.showAlert("Sucesso", "Feirante adicionado com sucesso!", AlertaController.AlertType.SUCCESS,
                    () -> {
                        if (saveHandler != null) {
                            saveHandler.accept(newFeirante);
                        }
                        // Clear fields for new entry
                        nomeField.clear();
                        cgmField.clear();
                        contatoField.clear();
                        donoNumeroField.clear();
                    });
        } catch (IllegalArgumentException e) {
            RootController.showAlert("Erro de Validação", e.getMessage(), AlertaController.AlertType.ERROR, null);
        } catch (Exception e) { // Capturar outras exceções, como NumberFormatException
            RootController.showAlert("Erro", "Erro ao adicionar feirante: " + e.getMessage(), AlertaController.AlertType.ERROR, null);
        }
    }

    @FXML
    private void handleCancelar() {
        if (closeHandler != null) {
            closeHandler.run();
        }
    }

    public void setCloseHandler(Runnable closeHandler) {
        this.closeHandler = closeHandler;
    }

    public void setSaveHandler(Consumer<Feirante> saveHandler) {
        this.saveHandler = saveHandler;
    }
}
