package com.example.controller;

import com.example.model.Feirante;
import com.example.service.FeiranteService;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.List;
import java.util.ArrayList;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.TilePane;

public class MainController implements Initializable {

    @FXML
    private TilePane feirantesGrid;

    private FeiranteService feiranteService = new FeiranteService();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadFeirantes();
    }

    private void loadFeirantes() {
        feirantesGrid.getChildren().clear(); // Clear existing cards

        List<Feirante> feiranteList = feiranteService.getAllFeirantes();

        // Add feirantes to the grid
        for (Feirante feirante : feiranteList) {
            feirantesGrid.getChildren().add(new FeiranteCard(
                    feirante.getNome(),
                    feirante.getCgm(),
                    feirante.getTelefone()
            ));
        }
    }
}