package com.example.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.example.model.Bancas;
import com.example.model.Feirante;
import com.example.service.BancasService;
import com.example.service.FeiranteService;
import com.example.service.FeirasService;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;

public class DashboardController {

    @FXML
    private Label totalFeirantesLabel;
    @FXML
    private Label totalBancasLabel;
    
    @FXML
    private PieChart distribuicaoTerrasChart;

    @FXML
    private BarChart<String, Number> barracasPorFeiraChart;

    @FXML
    public void initialize() {
        loadDashboardData();
    }

    private void loadDashboardData() {
        // Total Feirantes
        List<Feirante> feirantes = FeiranteService.getAllFeirantes();
        totalFeirantesLabel.setText(String.valueOf(feirantes.size()));

        // Total Bancas
        List<Bancas> bancas = BancasService.getAll();
        totalBancasLabel.setText(String.valueOf(bancas.size()));

        // Barracas por Feira (BarChart)
        Map<Integer, Long> bancasPorFeira = BancasService.getAll().stream()
                .collect(Collectors.groupingBy(Bancas::getFeira_id, Collectors.counting()));

        XYChart.Series<String, Number> bancasSeries = new XYChart.Series<>();
        FeirasService.getAllFeiras().forEach(feira -> {
            long count = bancasPorFeira.getOrDefault(feira.getId(), 0L);
            bancasSeries.getData().add(new XYChart.Data<>(feira.getNome(), count));
        });
        barracasPorFeiraChart.getData().clear();
        barracasPorFeiraChart.getData().add(bancasSeries);
        barracasPorFeiraChart.setLegendVisible(false);
        

        distribuicaoTerrasChart.setLegendVisible(true);
        distribuicaoTerrasChart.setLabelsVisible(false);
    }
}