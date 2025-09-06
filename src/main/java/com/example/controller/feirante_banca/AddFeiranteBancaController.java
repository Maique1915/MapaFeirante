package com.example.controller.feirante_banca;

import com.example.model.Bancas;
import com.example.model.Feirante;
import com.example.service.BancasService;
import com.example.service.FeiranteBancaService;
import com.example.service.FeiranteService;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList; // Import SortedList
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.util.StringConverter;

public class AddFeiranteBancaController {

    @FXML
    private ComboBox<Feirante> feiranteComboBox;

    @FXML
    private ComboBox<Bancas> bancaComboBox;

    private final ObservableList<Feirante> masterFeiranteList = FXCollections.observableArrayList();
    private final ObservableList<Bancas> masterBancaList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // --- Feirantes ---
        masterFeiranteList.addAll(FeiranteService.getAllFeirantes());
        FilteredList<Feirante> filteredFeirantes = new FilteredList<>(masterFeiranteList, p -> true);

        // **SOLUTION**: Wrap the FilteredList in a SortedList
        SortedList<Feirante> sortedFeirantes = new SortedList<>(filteredFeirantes);
        Platform.runLater(() -> {
            feiranteComboBox.setItems(sortedFeirantes);
            
        });

        feiranteComboBox.setEditable(true);
        feiranteComboBox.setPromptText("Selecione um Feirante");

        feiranteComboBox.setConverter(new StringConverter<Feirante>() {
            @Override
            public String toString(Feirante feirante) {
                return feirante != null ? feirante.toString() : "";
            }

            @Override
            public Feirante fromString(String string) {
                if (string == null || string.isEmpty())
                    return null;
                return masterFeiranteList.stream()
                        .filter(f -> f.toString().equalsIgnoreCase(string))
                        .findFirst()
                        .orElse(null);
            }
        });

        feiranteComboBox.getEditor().textProperty().addListener((obs, oldText, newText) -> {
            Feirante selectedFeirante = feiranteComboBox.getSelectionModel().getSelectedItem();
            if (selectedFeirante != null && feiranteComboBox.getConverter().toString(selectedFeirante).equalsIgnoreCase(newText)) {
                return;
            }

            filteredFeirantes.setPredicate(feirante -> {
                if (newText == null || newText.isEmpty())
                    return true;
                String lower = newText.toLowerCase();
                return feirante.toString().toLowerCase().contains(lower);
            });
        });

        // --- Bancas ---
        masterBancaList.addAll(BancasService.getAll());
        FilteredList<Bancas> filteredBancas = new FilteredList<>(masterBancaList, p -> true);
        
        // **SOLUTION**: Wrap the FilteredList in a SortedList
        SortedList<Bancas> sortedBancas = new SortedList<>(filteredBancas);
        Platform.runLater(() -> {
            bancaComboBox.setItems(sortedBancas);
            
        });

        bancaComboBox.setEditable(true);
        bancaComboBox.setPromptText("Selecione uma Banca");

        bancaComboBox.setConverter(new StringConverter<Bancas>() {
            @Override
            public String toString(Bancas banca) {
                return banca != null ? banca.toString() : "";
            }

            @Override
            public Bancas fromString(String string) {
                if (string == null || string.isEmpty())
                    return null;
                return masterBancaList.stream()
                        .filter(b -> b.toString().equalsIgnoreCase(string))
                        .findFirst()
                        .orElse(null);
            }
        });

        bancaComboBox.getEditor().textProperty().addListener((obs, oldText, newText) -> {
            Bancas selectedBanca = bancaComboBox.getSelectionModel().getSelectedItem();
            if (selectedBanca != null && bancaComboBox.getConverter().toString(selectedBanca).equalsIgnoreCase(newText)) {
                return;
            }

            filteredBancas.setPredicate(banca -> {
                if (newText == null || newText.isEmpty())
                    return true;
                String lower = newText.toLowerCase();
                return banca.toString().toLowerCase().contains(lower);
            });
        });
        System.out.println("Aplicação iniciada. Tente pesquisar nos ComboBoxes!");
    }

    private Runnable onSave;
    private Runnable onClose;

    public void setOnSave(Runnable onSave) {
        this.onSave = onSave;
    }

    public void setCloseHandler(Runnable onClose) {
        this.onClose = onClose;
    }

    @FXML
    private void handleSalvar() {
        Feirante selectedFeirante = feiranteComboBox.getSelectionModel().getSelectedItem();
        Bancas selectedBanca = bancaComboBox.getSelectionModel().getSelectedItem();

        if (selectedFeirante != null && selectedBanca != null) {
            FeiranteBancaService.addFeiranteToBanca(selectedFeirante.getId(), selectedBanca.getId());
            if (onSave != null) {
                onSave.run();
            }
            close();
        }
    }

    @FXML
    private void handleCancelar() {
        close();
    }

    private void close() {
        if (onClose != null) {
            onClose.run();
        }
    }
}