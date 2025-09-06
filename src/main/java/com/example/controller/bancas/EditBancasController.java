package com.example.controller.bancas;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.model.Bancas;

import com.example.model.Feiras;
import com.example.model.Secoes;
import com.example.service.BancasService;

import com.example.service.FeirasService;
import com.example.service.SecoesService;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.util.StringConverter;

import java.util.function.Consumer;

public class EditBancasController {

    @FXML
    private Label titleLabel;
    @FXML
    private TextField numeroField;
    
    @FXML
    private ComboBox<Secoes> secaoComboBox;
    @FXML
    private ComboBox<Feiras> feiraComboBox;
    

    private Bancas currentBanca;
    private Runnable closeHandler;
    private Consumer<Bancas> saveHandler;
    
    private final ObservableList<Secoes> masterSecoesList = FXCollections.observableArrayList();
    private final ObservableList<Feiras> masterFeirasList = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        titleLabel.setText("Editar Banca");
        
        numeroField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                numeroField.setText(newValue.replaceAll("[^\\d]", ""));
            }
        });

        setupSecaoComboBox();
        setupFeiraComboBox();
    }

    private void setupSecaoComboBox() {
        masterSecoesList.addAll(SecoesService.getAllSecoes());
        secaoComboBox.setItems(masterSecoesList);

        secaoComboBox.setConverter(new StringConverter<Secoes>() {
            @Override
            public String toString(Secoes secao) {
                return secao != null ? secao.getNome() : "";
            }

            @Override
            public Secoes fromString(String string) {
                return masterSecoesList.stream()
                        .filter(s -> s.getNome().equalsIgnoreCase(string))
                        .findFirst()
                        .orElse(null);
            }
        });
    }

    private void setupFeiraComboBox() {
        masterFeirasList.addAll(FeirasService.getAllFeiras());
        feiraComboBox.setItems(masterFeirasList);

        feiraComboBox.setConverter(new StringConverter<Feiras>() {
            @Override
            public String toString(Feiras feira) {
                return feira != null ? feira.getNome() : "";
            }

            @Override
            public Feiras fromString(String string) {
                return masterFeirasList.stream()
                        .filter(f -> f.getNome().equalsIgnoreCase(string))
                        .findFirst()
                        .orElse(null);
            }
        });
    }

    public void setBanca(Bancas banca) {
        this.currentBanca = banca;
        numeroField.setText(String.valueOf(banca.getNumero()));

        Secoes secao = masterSecoesList.stream()
                .filter(s -> s.getId() == banca.getSecao_id())
                .findFirst()
                .orElse(null);
        secaoComboBox.getSelectionModel().select(secao);

        Feiras feira = masterFeirasList.stream()
                .filter(f -> f.getId() == banca.getFeira_id())
                .findFirst()
                .orElse(null);
        feiraComboBox.getSelectionModel().select(feira);
    }

    @FXML
    private void handleSalvar() {
        try {
            int numero = Integer.parseInt(numeroField.getText());
            
            Secoes selectedSecao = secaoComboBox.getSelectionModel().getSelectedItem();
            Feiras selectedFeira = feiraComboBox.getSelectionModel().getSelectedItem();

            
            if (selectedSecao == null) {
                RootController.showAlert("Erro de Validação", "Por favor, selecione uma seção válida.", AlertaController.AlertType.ERROR, null);
                return;
            }
            if (selectedFeira == null) {
                RootController.showAlert("Erro de Validação", "Por favor, selecione uma feira válida.", AlertaController.AlertType.ERROR, null);
                return;
            }

            currentBanca.setNumero(numero);
            currentBanca.setSecao_id(selectedSecao.getId());
            currentBanca.setFeira_id(selectedFeira.getId());

            BancasService.updateBancas(currentBanca);
            RootController.showAlert("Sucesso", "Banca atualizada com sucesso!", AlertaController.AlertType.SUCCESS, () -> {
                if (saveHandler != null) {
                    saveHandler.accept(currentBanca);
                }
                if (closeHandler != null) {
                    closeHandler.run();
                }
            });
        } catch (NumberFormatException e) {
            RootController.showAlert("Erro de Formato", "Número da Banca deve ser um número válido.", AlertaController.AlertType.ERROR, null);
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