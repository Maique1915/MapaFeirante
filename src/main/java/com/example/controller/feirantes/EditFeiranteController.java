package com.example.controller.feirantes;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.model.Feirante;
import com.example.service.FeiranteService;
import com.example.utils.MaskUtil;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.util.function.Consumer;

public class EditFeiranteController {

    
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
    private Feirante currentFeirante;
    private Runnable closeHandler;
    private Consumer<Feirante> saveHandler;

    private boolean isUpdatingField = false; // Flag to prevent infinite loop

    @FXML
    private void initialize() {
        titleLabel.setText("Editar Feirante");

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

    public void setFeirante(Feirante feirante) {
        this.currentFeirante = feirante;
        if (feirante != null) {
            nomeField.setText(feirante.getNome());
            cgmField.setText(String.valueOf(feirante.getCgm()));
            contatoField.setText(feirante.getContato());
            donoNumeroField.setText(feirante.getDonoNumero());
        }
    }

    @FXML
    private void handleSalvar() {
        try {
            if (currentFeirante != null) {
                currentFeirante.setNome(nomeField.getText());
                currentFeirante.setCgm(Long.parseLong(cgmField.getText()));
                currentFeirante.setContato(contatoField.getText());
                currentFeirante.setDonoNumero(donoNumeroField.getText());
                feiranteService.updateFeirante(currentFeirante);
            }
            RootController.showAlert("Sucesso", "Feirante atualizado com sucesso!", AlertaController.AlertType.SUCCESS, () -> {
                if (saveHandler != null) {
                    saveHandler.accept(currentFeirante);
                }
                if (closeHandler != null) {
                    closeHandler.run();
                }
            });
        } catch (IllegalArgumentException e) {
            RootController.showAlert("Erro de Validação", e.getMessage(), AlertaController.AlertType.ERROR, null);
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
