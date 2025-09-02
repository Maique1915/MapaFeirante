package com.example.controller.bancas;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.model.Bancas;
import com.example.service.BancasService;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import java.util.function.Consumer;

public class EditBancasController {

    @FXML
    private TextField numeroField;
    @FXML
    private TextField cgmField;
    @FXML
    private TextField secaoIdField;
    @FXML
    private TextField feiraIdField;

    @FXML
    private Label titleLabel;

    private BancasService bancasService = new BancasService();
    private Bancas currentBanca;
    private Runnable closeHandler;
    private Consumer<Bancas> saveHandler;

    @FXML
    private void initialize() {
        titleLabel.setText("Editar Banca");
        // Assuming ID and CGM are not editable for existing bancas
        // cgmField.setEditable(false);
    }

    public void setBanca(Bancas banca) {
        this.currentBanca = banca;
        if (banca != null) {
            numeroField.setText(String.valueOf(banca.getNumero()));
            cgmField.setText(String.valueOf(banca.getCgm()));
            secaoIdField.setText(String.valueOf(banca.getSecao_id()));
            feiraIdField.setText(String.valueOf(banca.getFeira_id()));
        }
    }

    @FXML
    private void handleSalvar() {
        try {
            if (currentBanca != null) {
                currentBanca.setNumero(Integer.parseInt(numeroField.getText()));
                currentBanca.setCgm(Long.parseLong(cgmField.getText()));
                currentBanca.setSecao_id(Integer.parseInt(secaoIdField.getText()));
                currentBanca.setFeira_id(Integer.parseInt(feiraIdField.getText()));
                bancasService.updateBancas(currentBanca);
            }
            RootController.showAlert("Sucesso", "Banca atualizada com sucesso!", AlertaController.AlertType.SUCCESS, () -> {
                if (saveHandler != null) {
                    saveHandler.accept(currentBanca);
                }
                if (closeHandler != null) {
                    closeHandler.run();
                }
            });
        } catch (NumberFormatException e) {
            RootController.showAlert("Erro de Formato", "Número, CGM, ID da Seção e ID da Feira devem ser números válidos.", AlertaController.AlertType.ERROR, null);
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

    public void setSaveHandler(Consumer<Bancas> saveHandler) {
        this.saveHandler = saveHandler;
    }
}