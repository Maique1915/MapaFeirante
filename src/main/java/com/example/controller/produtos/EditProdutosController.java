package com.example.controller.produtos;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.model.Produtos;
import com.example.service.ProdutosService;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import java.util.function.Consumer;

public class EditProdutosController {

    @FXML
    private TextField nomeField;

    @FXML
    private Label titleLabel;

    private ProdutosService produtosService = new ProdutosService();
    private Produtos currentProduto;
    private Runnable closeHandler;
    private Consumer<Produtos> saveHandler;

    @FXML
    private void initialize() {
        titleLabel.setText("Editar Produto");
    }

    public void setProduto(Produtos produto) {
        this.currentProduto = produto;
        if (produto != null) {
            nomeField.setText(produto.getNome());
        }
    }

    @FXML
    private void handleSalvar() {
        try {
            if (currentProduto != null) {
                currentProduto.setNome(nomeField.getText());
                produtosService.updateProdutos(currentProduto);
            }
            RootController.showAlert("Sucesso", "Produto atualizado com sucesso!", AlertaController.AlertType.SUCCESS, () -> {
                if (saveHandler != null) {
                    saveHandler.accept(currentProduto);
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

    public void setSaveHandler(Consumer<Produtos> saveHandler) {
        this.saveHandler = saveHandler;
    }
}