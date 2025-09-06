package com.example.controller.feiras;

import java.util.function.Consumer;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.model.Feiras;
import com.example.service.FeirasService;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class EditFeirasController {

    @FXML
    private TextField nomeField;

    @FXML
    private Label titleLabel;

    private FeirasService feirasService = new FeirasService();
    private Feiras currentFeira;
    private Runnable closeHandler;
    private Consumer<Feiras> saveHandler;

    @FXML
    private void initialize() {
        titleLabel.setText("Editar Feira");
    }

    public void setFeira(Feiras feira) {
        this.currentFeira = feira;
        if (feira != null) {
            nomeField.setText(feira.getNome());
        }
    }

    @FXML
    private void handleSalvar() {
        try {
            if (currentFeira != null) {
                currentFeira.setNome(nomeField.getText());
                feirasService.updateFeiras(currentFeira);
            }
            RootController.showAlert("Sucesso", "Feira atualizada com sucesso!", AlertaController.AlertType.SUCCESS, () -> {
                if (saveHandler != null) {
                    saveHandler.accept(currentFeira);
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

    public void setSaveHandler(Consumer<Feiras> saveHandler) {
        this.saveHandler = saveHandler;
    }
}
