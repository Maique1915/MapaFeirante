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
    private TextField emailField;
    @FXML
    private TextField telefoneField;
    @FXML
    private TextField donoNumeroField;
    
    

    @FXML
    private Label titleLabel;

    private FeiranteService feiranteService = new FeiranteService();
    private Feirante currentFeirante;
    private Runnable closeHandler;
    private Consumer<Feirante> saveHandler;

    @FXML
    private void initialize() {
        titleLabel.setText("Editar Feirante");
        MaskUtil.applyPhoneMask(telefoneField);
        MaskUtil.applyUppercase(nomeField);
        MaskUtil.applyCgmMask(cgmField);
    }

    public void setFeirante(Feirante feirante) {
        this.currentFeirante = feirante;
        if (feirante != null) {
            nomeField.setText(feirante.getNome());
            cgmField.setText(feirante.getCgm());
            emailField.setText(feirante.getEmail());
            telefoneField.setText(feirante.getTelefone());
            donoNumeroField.setText(feirante.getDonoNumero());
        }
    }

    @FXML
    private void handleSalvar() {
        try {
            if (currentFeirante != null) {
                currentFeirante.setNome(nomeField.getText());
                currentFeirante.setCgm(cgmField.getText());
                currentFeirante.setEmail(emailField.getText());
                currentFeirante.setTelefone(telefoneField.getText());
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
