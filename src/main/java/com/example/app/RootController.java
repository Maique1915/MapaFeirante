package com.example.app;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import com.example.controller.AlertaController;

import java.io.IOException;

public class RootController {

    @FXML
    private VBox sidebar;

    @FXML
    private StackPane contentArea;

    private static StackPane staticContentArea;

    @FXML
    public void initialize() {
        staticContentArea = contentArea;
        loadPesquisaView();
    }

    public static void showAlert(String title, String message, AlertaController.AlertType type, Runnable okCallback) {
        try {
            FXMLLoader loader = new FXMLLoader(RootController.class.getResource("/com/example/view/alerta.fxml"));
            VBox alertDialog = loader.load();
            AlertaController alertaController = loader.getController();

            alertaController.setAlert(title, message, type, staticContentArea);
            alertaController.setOkCallback(okCallback);

            VBox overlay = new VBox();
            overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5);");
            overlay.setAlignment(javafx.geometry.Pos.CENTER);
            overlay.getChildren().add(alertDialog);
            
            staticContentArea.getChildren().add(overlay);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void loadPesquisaView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/view/feirantes/main.fxml"));
            Parent pesquisaView = loader.load();
            contentArea.getChildren().setAll(pesquisaView);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void loadGerenciarFeirantesView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/view/feirantes/view.fxml"));
            Parent gerenciarView = loader.load();
            contentArea.getChildren().setAll(gerenciarView);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void loadGerenciarFeirasView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/view/feiras/view.fxml"));
            Parent gerenciarView = loader.load();
            contentArea.getChildren().setAll(gerenciarView);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void loadGerenciarProdutosView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/view/produtos/view.fxml"));
            Parent gerenciarView = loader.load();
            contentArea.getChildren().setAll(gerenciarView);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void loadGerenciarSecoesView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/view/secoes/view.fxml"));
            Parent gerenciarView = loader.load();
            contentArea.getChildren().setAll(gerenciarView);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void loadGerenciarFeiranteFeiraView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/view/feirante_feira/view.fxml"));
            Parent gerenciarView = loader.load();
            contentArea.getChildren().setAll(gerenciarView);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void loadGerenciarFeiranteProdutoView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/view/feirante_produto/view.fxml"));
            Parent gerenciarView = loader.load();
            contentArea.getChildren().setAll(gerenciarView);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void loadGerenciarBancasView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/view/bancas/view.fxml"));
            Parent gerenciarView = loader.load();
            contentArea.getChildren().setAll(gerenciarView);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void loadGerenciarFeiranteBancaView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/view/feirante_banca/view.fxml"));
            Parent gerenciarView = loader.load();
            contentArea.getChildren().setAll(gerenciarView);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void loadDashboardView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/view/dashboard.fxml"));
            Parent dashboardView = loader.load();
            contentArea.getChildren().setAll(dashboardView);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}