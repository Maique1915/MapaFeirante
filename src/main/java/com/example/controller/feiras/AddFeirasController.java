package com.example.controller.feiras;

import java.util.function.Consumer;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.model.Feiras;
import com.example.service.FeirasService;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class AddFeirasController {

    @FXML
    private TextField nomeField;
    @FXML
    private TextField localField;
    @FXML
    private TextField dataField;

    @FXML
    private Label titleLabel;

    private FeirasService feirasService = new FeirasService();
    private Runnable closeHandler;
    private Consumer<Feiras> saveHandler;

    @FXML
    private void initialize() {
        titleLabel.setText("Adicionar Feira");
    }

    @FXML
    private void handleSalvar() {
        try {
            Feiras newFeira = new Feiras(
                    nomeField.getText(),
                    localField.getText(),
                    dataField.getText()
            );
            feirasService.addFeiras(newFeira);
            RootController.showAlert("Sucesso", "Feira adicionada com sucesso!", AlertaController.AlertType.SUCCESS, () -> {
                if (saveHandler != null) {
                    saveHandler.accept(newFeira);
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
