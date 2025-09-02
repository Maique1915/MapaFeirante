package com.example.controller.feirante_feira;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.model.FeiranteFeira;
import com.example.service.FeiranteFeiraService;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import java.util.function.Consumer;

public class EditFeiranteFeiraController {

    @FXML
    private TextField idFeiranteField;
    @FXML
    private TextField idFeiraField;

    @FXML
    private Label titleLabel;

    private FeiranteFeiraService feiranteFeiraService = new FeiranteFeiraService();
    private FeiranteFeira currentFeiranteFeira;
    private Runnable closeHandler;
    private Consumer<FeiranteFeira> saveHandler;

    @FXML
    private void initialize() {
        titleLabel.setText("Editar Associação Feirante-Feira");
        idFeiranteField.setEditable(false);
        idFeiraField.setEditable(false);
    }

    public void setFeiranteFeira(FeiranteFeira feiranteFeira) {
        this.currentFeiranteFeira = feiranteFeira;
        if (feiranteFeira != null) {
            idFeiranteField.setText(String.valueOf(feiranteFeira.getIdFeirante()));
            idFeiraField.setText(String.valueOf(feiranteFeira.getIdFeira()));
        }
    }

    @FXML
    private void handleSalvar() {
        try {
            if (currentFeiranteFeira != null) {
                // No fields to update directly in FeiranteFeira model based on current structure
                // If there were, they would be set here before calling update
                feiranteFeiraService.updateFeiranteFeira(currentFeiranteFeira);
            }
            RootController.showAlert("Sucesso", "Associação Feirante-Feira atualizada com sucesso!", AlertaController.AlertType.SUCCESS, () -> {
                if (saveHandler != null) {
                    saveHandler.accept(currentFeiranteFeira);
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

    public void setSaveHandler(Consumer<FeiranteFeira> saveHandler) {
        this.saveHandler = saveHandler;
    }
}