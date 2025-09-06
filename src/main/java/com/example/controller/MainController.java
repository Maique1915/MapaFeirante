package com.example.controller;

import java.net.URL;
import java.util.ArrayList; // Added
import java.util.List;
import java.util.ResourceBundle; // Added
import java.util.stream.Collectors; // Added

import com.example.model.Bancas; // Added
import com.example.model.Feirante; // Added
import com.example.model.Feiras;
import com.example.model.Secoes;
import com.example.service.BancasService;
import com.example.service.FeiranteService;
import com.example.service.FeirasService;
import com.example.service.SecoesService;
import com.example.service.FeiranteBancaService;
import java.util.stream.Stream;

import com.example.utils.MaskUtil; // Added

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField; // Added
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.TilePane;

public class MainController implements Initializable {

    @FXML
    private TilePane feirantesGrid;

    @FXML
    private RadioButton cgmRadioButton;
    @FXML
    private RadioButton nomeFeiranteRadioButton;
    @FXML
    private RadioButton bancaRadioButton; // Added
    @FXML
    private RadioButton contatoRadioButton; // Added
    @FXML
    private ToggleGroup searchTypeGroup;
    @FXML
    private TextField searchTextField;

    private boolean isUpdatingSearchField = false; // Flag to prevent infinite loop

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadFeirantes(FeiranteService.getAllFeirantes());

        // Add a single listener to searchTextField for dynamic masking
        searchTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (isUpdatingSearchField) {
                return;
            }

            String formattedValue = newValue;
            if (searchTypeGroup.getSelectedToggle() == cgmRadioButton) {
                formattedValue = MaskUtil.formatCgm(newValue);
            } else if (searchTypeGroup.getSelectedToggle() == nomeFeiranteRadioButton || searchTypeGroup.getSelectedToggle() == bancaRadioButton) { // Modified
                formattedValue = MaskUtil.formatUppercase(newValue);
            } else if (searchTypeGroup.getSelectedToggle() == contatoRadioButton) {
                formattedValue = MaskUtil.formatPhone(newValue);
            }

            if (!newValue.equals(formattedValue)) {
                isUpdatingSearchField = true;
                searchTextField.setText(formattedValue);
                isUpdatingSearchField = false;
            }
        });

        // Add listeners to radio buttons to clear search field and apply initial mask
        searchTypeGroup.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            searchTextField.clear(); // Clear the text field
            // The textProperty listener will apply the mask when text is entered
        });

        // Apply initial mask based on selected radio button (CGM is default selected)
        // No need to explicitly apply mask here, as the textProperty listener will handle it when text is entered.
    }

    private void loadFeirantes(List<Feirante> feiranteList) { // Added argument
        feirantesGrid.getChildren().clear(); // Clear existing cards

        // Add feirantes to the grid
        for (Feirante feirante : feiranteList) {
            List<String> bancasInfo = new ArrayList<>();
            List<Bancas> bancasDoFeirante = FeiranteBancaService.getBancasByFeiranteId(feirante.getId());

            if (bancasDoFeirante != null) {
                for (Bancas banca : bancasDoFeirante) {
                    Secoes secao = SecoesService.getSecoesById(banca.getSecao_id());
                    Feiras feira = FeirasService.getFeirasById(banca.getFeira_id());
                    
                    String secaoNome = (secao != null) ? secao.getNome() : "N/A";
                    String feiraNome = (feira != null) ? feira.getNome() : "N/A";

                    bancasInfo.add("Banca " + banca.getNumero() + " (" + secaoNome + " em " + feiraNome + ")");
                }
            }

            String[] bancasArray = bancasInfo.toArray(new String[0]);

            feirantesGrid.getChildren().add(new FeiranteCard(
                    feirante.getNome(),
                    feirante.getId(),
                    feirante.getContato(),
                    bancasArray
            ));
        }
    }

    @FXML
    private void handleSearch() {
        String query = searchTextField.getText().toLowerCase();
        List<Feirante> allFeirantes = FeiranteService.getAllFeirantes();
        List<Feirante> filteredFeirantes = new ArrayList<>();

        if (query.isEmpty()) {
            loadFeirantes(allFeirantes);
            return;
        }

        if (searchTypeGroup.getSelectedToggle() == cgmRadioButton) {
            filteredFeirantes = allFeirantes.stream()
                    .filter(feirante -> String.valueOf(feirante.getCgm()).contains(query))
                    .collect(Collectors.toList());
        } else if (searchTypeGroup.getSelectedToggle() == nomeFeiranteRadioButton) {
            filteredFeirantes = allFeirantes.stream()
                    .filter(feirante -> feirante.getNome().toLowerCase().contains(query))
                    .collect(Collectors.toList());
        } else if (searchTypeGroup.getSelectedToggle() == contatoRadioButton) {
            filteredFeirantes = allFeirantes.stream()
                    .filter(feirante -> feirante.getContato() != null && feirante.getContato().toLowerCase().contains(query))
                    .collect(Collectors.toList());
        } else if (searchTypeGroup.getSelectedToggle() == bancaRadioButton) {
            List<Bancas> allBancas = BancasService.getAll();
            List<Bancas> matchingBancas = allBancas.stream()
                .filter(banca -> {
                    Secoes secao = SecoesService.getSecoesById(banca.getSecao_id());
                    Feiras feira = FeirasService.getFeirasById(banca.getFeira_id());
                    
                    String secaoNome = (secao != null) ? secao.getNome() : "N/A";
                    String feiraNome = (feira != null) ? feira.getNome() : "N/A";
                    String formattedBanca = "Banca " + banca.getNumero() + " (" + secaoNome + " em " + feiraNome + ")";

                    return formattedBanca.toLowerCase().contains(query);
                })
                .collect(Collectors.toList());

            filteredFeirantes = matchingBancas.stream()
                .flatMap(banca -> {
                    List<Feirante> feirantesForBanca = FeiranteBancaService.getFeirantesByBancaId(banca.getId());
                    return feirantesForBanca != null ? feirantesForBanca.stream() : Stream.empty();
                })
                .distinct()
                .collect(Collectors.toList());
        }

        loadFeirantes(filteredFeirantes);
    }
}