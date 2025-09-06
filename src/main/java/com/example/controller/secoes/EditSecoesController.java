package com.example.controller.secoes;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.model.Secoes;
import com.example.service.SecoesService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.function.Consumer;

public class EditSecoesController {

    @FXML
    private TextField nomeField;
    @FXML
    private TextField idField;

    @FXML
    private Label titleLabel;

    private SecoesService secoesService = new SecoesService();
    private Secoes currentSecao;
    private Runnable closeHandler;
    private Consumer<Secoes> saveHandler;

    @FXML
    private void initialize() {
        titleLabel.setText("Editar Seção");
        idField.setDisable(true);
    }

    public void setSecoes(Secoes secao) {
        this.currentSecao = secao;
        if (secao != null) {
            idField.setText(String.valueOf(secao.getId()));
            nomeField.setText(secao.getNome());
        }
    }

    @FXML
    private void handleSalvar() {
        try {
            if (currentSecao != null) {
                currentSecao.setNome(nomeField.getText());
                secoesService.updateSecoes(currentSecao);
            }
            RootController.showAlert("Sucesso", "Seção atualizada com sucesso!", AlertaController.AlertType.SUCCESS, () -> {
                if (saveHandler != null) {
                    saveHandler.accept(currentSecao);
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

    public void setSaveHandler(Consumer<Secoes> saveHandler) {
        this.saveHandler = saveHandler;
    }
}