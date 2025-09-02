package com.example.controller.bancas;

import java.io.IOException;

import org.kordamp.ikonli.javafx.FontIcon;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.controller.ConfirmacaoController;
import com.example.controller.bancas.AddBancasController;
import com.example.controller.bancas.EditBancasController;
import com.example.model.Bancas;
import com.example.service.BancasService;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class GerenciarBancasController {

    @FXML
    private StackPane rootStackPane;
    private VBox overlay;
    @FXML
    private TableView<Bancas> tableView;
    @FXML
    private TableColumn<Bancas, Integer> idColumn;
    @FXML
    private TableColumn<Bancas, Integer> numeroColumn;
    @FXML
    private TableColumn<Bancas, Long> cgmColumn;
    @FXML
    private TableColumn<Bancas, Integer> secaoIdColumn;
    @FXML
    private TableColumn<Bancas, Integer> feiraIdColumn;
    @FXML
    private TableColumn<Bancas, Void> acoesColumn;

    private final ObservableList<Bancas> bancas = FXCollections.observableArrayList();
    private BancasService bancasService = new BancasService();

    @FXML
    public void initialize() {
        // Initialize columns and load data here
        // For now, just a placeholder
        System.out.println("GerenciarBancasController initialized.");
        idColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getId()));
        numeroColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getNumero()));
        cgmColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getCgm()));
        secaoIdColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getSecao_id()));
        feiraIdColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getFeira_id()));

        addActionsToTable();

        loadBancas();
    }

    private void addActionsToTable() {
        acoesColumn.setCellFactory(param -> new TableCell<>() {
            private final MenuButton menuButton = new MenuButton("...");
            private final MenuItem editarItem = new MenuItem("Editar");
            private final MenuItem apagarItem = new MenuItem("Apagar");

            {
                editarItem.setGraphic(new FontIcon("fas-pencil-alt"));
                apagarItem.setGraphic(new FontIcon("fas-trash-alt"));
                menuButton.getItems().addAll(editarItem, apagarItem);

                editarItem.setOnAction(event -> {
                    Bancas banca = getTableView().getItems().get(getIndex());
                    handleEditarBanca(banca);
                });

                apagarItem.setOnAction(event -> {
                    Bancas banca = getTableView().getItems().get(getIndex());
                    handleApagarBanca(banca);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    HBox box = new HBox(menuButton);
                    box.setAlignment(Pos.CENTER);
                    setGraphic(box);
                }
            }
        });
    }

    private void loadBancas() {
        bancas.clear();
        bancas.addAll(bancasService.getAllBancas());
    }

    @FXML
    private void handleAdicionarBanca() {
        showBancasForm(null);
    }

    private void handleEditarBanca(Bancas banca) {
        showBancasForm(banca);
    }

    private void handleApagarBanca(Bancas banca) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("confirmacao.fxml"));
            VBox confirmDialog = loader.load();
            ConfirmacaoController confirmacaoController = loader.getController();

            overlay = new VBox();
            overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5);");
            overlay.setAlignment(Pos.CENTER);
            overlay.getChildren().add(confirmDialog);
            
            rootStackPane.getChildren().add(overlay);

            confirmacaoController.setDialog(
                "Confirmar Exclusão",
                "Essa ação não pode ser desfeita. Isso irá apagar permanentemente a banca " + banca.getNumero() + ".",
                "Apagar",
                () -> {
                    try {
                        bancasService.deleteBancas(banca.getId());
                        loadBancas(); // Refresh the list after deletion
                        RootController.showAlert("Sucesso", "Banca apagada com sucesso!", AlertaController.AlertType.SUCCESS, null);
                    } catch (Exception e) {
                        RootController.showAlert("Erro ao Apagar", e.getMessage(), AlertaController.AlertType.ERROR, null);
                    }
                },
                () -> {
                    // No action needed on cancel, dialog closes automatically
                }
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showBancasForm(Bancas banca) {
         try {
            FXMLLoader loader;
            Parent form;
            Object controller;

            overlay = new VBox(); // Use class-level overlay

            if (banca == null) {
                loader = new FXMLLoader(getClass().getResource("/com/example/view/bancas/add.fxml"));
                form = loader.load();
                AddBancasController addController = loader.getController();
                controller = addController;
                addController.setCloseHandler(() -> rootStackPane.getChildren().remove(overlay));
                addController.setSaveHandler(f -> {
                    loadBancas(); // Refresh the list after add
                    rootStackPane.getChildren().remove(overlay);
                });
            } else {
                loader = new FXMLLoader(getClass().getResource("/com/example/view/bancas/edit.fxml"));
                form = loader.load();
                EditBancasController editController = loader.getController();
                controller = editController;
                editController.setBanca(banca);
                editController.setCloseHandler(() -> rootStackPane.getChildren().remove(overlay));
                editController.setSaveHandler(f -> {
                    loadBancas(); // Refresh the list after edit
                    rootStackPane.getChildren().remove(overlay);
                });
            }
            
            overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5);");
            overlay.setAlignment(Pos.CENTER);
            overlay.getChildren().add(form);
            
            rootStackPane.getChildren().add(overlay);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}