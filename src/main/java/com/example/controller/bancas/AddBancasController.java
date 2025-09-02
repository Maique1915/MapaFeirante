package com.example.controller.bancas;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.model.Bancas;
import com.example.model.Feirante;
import com.example.service.BancasService;
import com.example.service.FeiranteService;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.collections.ObservableList;
import javafx.collections.FXCollections;
import javafx.util.StringConverter;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.application.Platform;
import javafx.scene.control.ComboBox;

import java.util.function.Consumer;

public class AddBancasController {

    @FXML
    private TextField numeroField;
    @FXML
    private TextField feiranteInput;
    @FXML
    private Button verificarFeiranteButton;
    @FXML
    private TextField secaoIdField;
    @FXML
    private TextField feiraIdField;
    @FXML
    private ComboBox<Feirante> feiranteComboBox;

    @FXML
    private Label titleLabel;

    private BancasService bancasService = new BancasService();
    private FeiranteService feiranteService = new FeiranteService();
    private ObservableList<Feirante> masterFeiranteList = FXCollections.observableArrayList();
    private Runnable closeHandler;
    private Consumer<Bancas> saveHandler;

    @FXML
    private void initialize() {
        titleLabel.setText("Adicionar Banca");

        // Carregar feirantes
        masterFeiranteList.addAll(feiranteService.getAllFeirantes());

        // Configurar o ComboBox
        feiranteComboBox.setConverter(new StringConverter<Feirante>() {
            @Override
            public String toString(Feirante feirante) {
                return feirante != null ? feirante.getNome() + " (" + feirante.getCgm() + ")" : "";
            }

            @Override
            public Feirante fromString(String string) {
                // Tenta encontrar um feirante que corresponda ao texto digitado
                for (Feirante feirante : masterFeiranteList) {
                    if (feirante.getNome().equalsIgnoreCase(string) || feirante.getCgm().equalsIgnoreCase(string)) {
                        return feirante;
                    }
                }
                // Se não encontrar, tenta parsear o CGM diretamente
                try {
                    long cgm = Long.parseLong(string);
                    for (Feirante feirante : masterFeiranteList) {
                        if (Long.parseLong(feirante.getCgm()) == cgm) {
                            return feirante;
                        }
                    }
                } catch (NumberFormatException e) {
                    // Ignorar, não é um CGM válido
                }
                return null; // Retorna null se nenhum feirante corresponder
            }
        });

        // Criar uma FilteredList para a filtragem
        FilteredList<Feirante> filteredData = new FilteredList<>(masterFeiranteList, p -> true);

        // Definir o predicado de filtragem
        feiranteComboBox.getEditor().textProperty().addListener((obs, oldText, newText) -> {
            filteredData.setPredicate(feirante -> {
                if (newText == null || newText.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newText.toLowerCase();
                if (feirante.getNome().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (feirante.getCgm().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                }
                return false;
            });
        });

        // Criar uma SortedList a partir da FilteredList
        SortedList<Feirante> sortedData = new SortedList<>(filteredData);

        // Vincular a SortedList ao ComboBox
        Platform.runLater(() -> feiranteComboBox.setItems(sortedData));

        // Adicionar listener para lidar com a seleção quando o usuário para de digitar
        feiranteComboBox.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (!isNowFocused && feiranteComboBox.getSelectionModel().getSelectedItem() == null && !feiranteComboBox.getEditor().getText().isEmpty()) {
                Platform.runLater(() -> {
                    // Se o ComboBox perdeu o foco, não há seleção e o texto não está vazio,
                    // tenta encontrar um feirante que corresponda ao texto digitado
                    String typedText = feiranteComboBox.getEditor().getText();
                    Feirante foundFeirante = null;
                    for (Feirante feirante : masterFeiranteList) {
                        if (feirante.getNome().equalsIgnoreCase(typedText) || feirante.getCgm().equalsIgnoreCase(typedText)) {
                            foundFeirante = feirante;
                            break;
                        }
                    }
                    if (foundFeirante != null) {
                        feiranteComboBox.getSelectionModel().select(foundFeirante);
                    } else {
                        // Limpa o texto se não encontrar correspondência
                        feiranteComboBox.getEditor().setText("");
                    }
                });
            }
        });
    }

    @FXML
    private void handleSalvar() {
        try {
            Feirante selectedFeirante = feiranteComboBox.getSelectionModel().getSelectedItem();
            if (selectedFeirante == null) {
                RootController.showAlert("Erro de Validação", "Selecione um feirante válido.", AlertaController.AlertType.ERROR, null);
                return;
            }

            Bancas newBanca = new Bancas(
                    0, // ID will be generated by the database
                    Integer.parseInt(numeroField.getText()),
                    Long.parseLong(selectedFeirante.getCgm()),
                    Integer.parseInt(secaoIdField.getText()),
                    Integer.parseInt(feiraIdField.getText())
            );
            bancasService.addBancas(newBanca);
            RootController.showAlert("Sucesso", "Banca adicionada com sucesso!", AlertaController.AlertType.SUCCESS, () -> {
                if (saveHandler != null) {
                    saveHandler.accept(newBanca);
                }
                if (closeHandler != null) {
                    closeHandler.run();
                }
            });
        } catch (NumberFormatException e) {
            RootController.showAlert("Erro de Formato", "Número, ID da Seção e ID da Feira devem ser números válidos.", AlertaController.AlertType.ERROR, null);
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