package com.example.controller.feirante_produto;

import java.io.IOException;

import org.kordamp.ikonli.javafx.FontIcon;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.controller.ConfirmacaoController;
import com.example.controller.feirante_produto.AddFeiranteProdutoController;
import com.example.controller.feirante_produto.EditFeiranteProdutoController;
import com.example.model.FeiranteProduto;
import com.example.service.FeiranteProdutoService;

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

public class GerenciarFeiranteProdutoController {

    @FXML
    private StackPane rootStackPane;
    private VBox overlay;
    @FXML
    private TableView<FeiranteProduto> tableView;
    @FXML
    private TableColumn<FeiranteProduto, Integer> idColumn;
    @FXML
    private TableColumn<FeiranteProduto, Long> cgmColumn;
    @FXML
    private TableColumn<FeiranteProduto, Integer> produtoIdColumn;
    @FXML
    private TableColumn<FeiranteProduto, Void> acoesColumn;

    private final ObservableList<FeiranteProduto> feiranteProdutos = FXCollections.observableArrayList();
    private FeiranteProdutoService feiranteProdutoService = new FeiranteProdutoService();

    @FXML
    public void initialize() {
        // Initialize columns and load data here
        // For now, just a placeholder
        System.out.println("GerenciarFeiranteProdutoController initialized.");
        idColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getId()));
        cgmColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getCgm()));
        produtoIdColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getProduto_id()));

        addActionsToTable();

        loadFeiranteProdutos();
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
                    FeiranteProduto feiranteProduto = getTableView().getItems().get(getIndex());
                    handleEditarFeiranteProduto(feiranteProduto);
                });

                apagarItem.setOnAction(event -> {
                    FeiranteProduto feiranteProduto = getTableView().getItems().get(getIndex());
                    handleApagarFeiranteProduto(feiranteProduto);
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

    private void loadFeiranteProdutos() {
        feiranteProdutos.clear();
        feiranteProdutos.addAll(feiranteProdutoService.getAllFeiranteProdutos());
    }

    @FXML
    private void handleAdicionarFeiranteProduto() {
        showFeiranteProdutoForm(null);
    }

    private void handleEditarFeiranteProduto(FeiranteProduto feiranteProduto) {
        showFeiranteProdutoForm(feiranteProduto);
    }

    private void handleApagarFeiranteProduto(FeiranteProduto feiranteProduto) {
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
                "Essa ação não pode ser desfeita. Isso irá apagar permanentemente a associação " + feiranteProduto.getId() + ".",
                "Apagar",
                () -> {
                    try {
                        feiranteProdutoService.deleteFeiranteProduto(feiranteProduto.getId());
                        loadFeiranteProdutos(); // Refresh the list after deletion
                        RootController.showAlert("Sucesso", "Associação apagada com sucesso!", AlertaController.AlertType.SUCCESS, null);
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

    private void showFeiranteProdutoForm(FeiranteProduto feiranteProduto) {
         try {
            FXMLLoader loader;
            Parent form;
            Object controller;

            overlay = new VBox(); // Use class-level overlay

            if (feiranteProduto == null) {
                loader = new FXMLLoader(getClass().getResource("/com/example/view/feirante_produto/add.fxml"));
                form = loader.load();
                AddFeiranteProdutoController addController = loader.getController();
                controller = addController;
                addController.setCloseHandler(() -> rootStackPane.getChildren().remove(overlay));
                addController.setSaveHandler(f -> {
                    loadFeiranteProdutos(); // Refresh the list after add
                    rootStackPane.getChildren().remove(overlay);
                });
            } else {
                loader = new FXMLLoader(getClass().getResource("/com/example/view/feirante_produto/edit.fxml"));
                form = loader.load();
                EditFeiranteProdutoController editController = loader.getController();
                controller = editController;
                editController.setFeiranteProduto(feiranteProduto);
                editController.setCloseHandler(() -> rootStackPane.getChildren().remove(overlay));
                editController.setSaveHandler(f -> {
                    loadFeiranteProdutos(); // Refresh the list after edit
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