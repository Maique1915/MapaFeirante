package com.example.controller.feirante_produto;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.model.FeiranteProduto;
import com.example.service.FeiranteProdutoService;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import java.util.function.Consumer;

public class EditFeiranteProdutoController {

    @FXML
    private TextField cgmField;
    @FXML
    private TextField produtoIdField;

    @FXML
    private Label titleLabel;

    private FeiranteProdutoService feiranteProdutoService = new FeiranteProdutoService();
    private FeiranteProduto currentFeiranteProduto;
    private Runnable closeHandler;
    private Consumer<FeiranteProduto> saveHandler;

    @FXML
    private void initialize() {
        titleLabel.setText("Editar Associação Feirante-Produto");
        cgmField.setEditable(false);
        produtoIdField.setEditable(false);
    }

    public void setFeiranteProduto(FeiranteProduto feiranteProduto) {
        this.currentFeiranteProduto = feiranteProduto;
        if (feiranteProduto != null) {
            cgmField.setText(String.valueOf(feiranteProduto.getCgm()));
            produtoIdField.setText(String.valueOf(feiranteProduto.getProduto_id()));
        }
    }

    @FXML
    private void handleSalvar() {
        try {
            if (currentFeiranteProduto != null) {
                // No fields to update directly in FeiranteProduto model based on current structure
                // If there were, they would be set here before calling update
                feiranteProdutoService.updateFeiranteProduto(currentFeiranteProduto);
            }
            RootController.showAlert("Sucesso", "Associação Feirante-Produto atualizada com sucesso!", AlertaController.AlertType.SUCCESS, () -> {
                if (saveHandler != null) {
                    saveHandler.accept(currentFeiranteProduto);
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

    public void setSaveHandler(Consumer<FeiranteProduto> saveHandler) {
        this.saveHandler = saveHandler;
    }
}