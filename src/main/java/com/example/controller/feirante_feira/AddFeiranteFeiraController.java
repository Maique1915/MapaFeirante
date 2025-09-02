package com.example.controller.feirante_feira;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.model.Feirante;
import com.example.model.FeiranteFeira;
import com.example.service.FeiranteFeiraService;
import com.example.service.FeiranteService;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.function.Consumer;

public class AddFeiranteFeiraController {

    @FXML
    private TextField feiranteInput;
    @FXML
    private Button verificarFeiranteButton;
    @FXML
    private TextField feiraIdField;

    @FXML
    private Label titleLabel;

    private FeiranteFeiraService feiranteFeiraService = new FeiranteFeiraService();
    private FeiranteService feiranteService = new FeiranteService();
    private Feirante selectedFeirante; // Para armazenar o feirante verificado
    private Runnable closeHandler;
    private Consumer<FeiranteFeira> saveHandler;

    @FXML
    private void initialize() {
        titleLabel.setText("Adicionar Associação Feirante-Feira");
        setFieldsEditable(false); // Desabilita os campos inicialmente
        verificarFeiranteButton.setOnAction(event -> handleVerificarFeirante());
    }

    private void setFieldsEditable(boolean editable) {
        feiraIdField.setDisable(!editable);
    }

    @FXML
    private void handleVerificarFeirante() {
        String input = feiranteInput.getText();
        if (input == null || input.trim().isEmpty()) {
            RootController.showAlert("Erro de Validação", "Por favor, insira o CGM ou Nome do Feirante.", AlertaController.AlertType.ERROR, null);
            return;
        }

        try {
            // Tenta buscar por CGM
            long cgm = Long.parseLong(input);
            selectedFeirante = feiranteService.getFeiranteByCgm(cgm);
        } catch (NumberFormatException e) {
            // Se não for um CGM, tenta buscar por nome
            selectedFeirante = feiranteService.getFeiranteByNome(input);
        }

        if (selectedFeirante != null) {
            RootController.showAlert("Sucesso", "Feirante encontrado: " + selectedFeirante.getNome() + " (CGM: " + selectedFeirante.getCgm() + ")", AlertaController.AlertType.SUCCESS, () -> {
                setFieldsEditable(true); // Habilita os campos
                feiranteInput.setDisable(true); // Desabilita o campo de input do feirante
                verificarFeiranteButton.setDisable(true); // Desabilita o botão de verificar
            });
        } else {
            RootController.showAlert("Feirante Não Encontrado", "Nenhum feirante encontrado com o CGM ou Nome informado.", AlertaController.AlertType.ERROR, null);
            setFieldsEditable(false); // Garante que os campos estejam desabilitados
        }
    }

    @FXML
    private void handleSalvar() {
        if (selectedFeirante == null) {
            RootController.showAlert("Erro de Validação", "Por favor, verifique o feirante antes de salvar.", AlertaController.AlertType.ERROR, null);
            return;
        }

        try {
            FeiranteFeira newFeiranteFeira = new FeiranteFeira(
                    selectedFeirante.getIdFeirante(),
                    Integer.parseInt(feiraIdField.getText())
            );
            feiranteFeiraService.addFeiranteFeira(newFeiranteFeira);
            RootController.showAlert("Sucesso", "Associação Feirante-Feira adicionada com sucesso!", AlertaController.AlertType.SUCCESS, () -> {
                if (saveHandler != null) {
                    saveHandler.accept(newFeiranteFeira);
                }
                if (closeHandler != null) {
                    closeHandler.run();
                }
            });
        } catch (NumberFormatException e) {
            RootController.showAlert("Erro de Formato", "ID da Feira deve ser um número válido.", AlertaController.AlertType.ERROR, null);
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