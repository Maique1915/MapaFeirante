package com.example.controller.produtos;

import java.io.IOException;

import org.kordamp.ikonli.javafx.FontIcon;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.controller.ConfirmacaoController;
import com.example.controller.produtos.AddProdutosController;
import com.example.controller.produtos.EditProdutosController;
import com.example.controller.produtos.AddProdutosController;
import com.example.controller.produtos.EditProdutosController;
import com.example.controller.produtos.AddProdutosController;
import com.example.controller.produtos.EditProdutosController;
import com.example.controller.produtos.AddProdutosController;
import com.example.controller.produtos.EditProdutosController;
import com.example.model.Produtos;
import com.example.service.ProdutosService;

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

public class GerenciarProdutosController {

    @FXML
    private StackPane rootStackPane;
    private VBox overlay;
    @FXML
    private TableView<Produtos> tableView;
    @FXML
    private TableColumn<Produtos, Integer> idColumn;
    @FXML
    private TableColumn<Produtos, String> nomeColumn;
    @FXML
    private TableColumn<Produtos, Void> acoesColumn;

    private final ObservableList<Produtos> produtos = FXCollections.observableArrayList();
    private ProdutosService produtosService = new ProdutosService();

    @FXML
    public void initialize() {
        // Initialize columns and load data here
        // For now, just a placeholder
        System.out.println("GerenciarProdutosController initialized.");
        idColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getId()));
        nomeColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNome()));

        addActionsToTable();

        loadProdutos();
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
                    Produtos produto = getTableView().getItems().get(getIndex());
                    handleEditarProduto(produto);
                });

                apagarItem.setOnAction(event -> {
                    Produtos produto = getTableView().getItems().get(getIndex());
                    handleApagarProduto(produto);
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

    private void loadProdutos() {
        produtos.clear();
        produtos.addAll(produtosService.getAllProdutos());
    }

    @FXML
    private void handleAdicionarProduto() {
        showProdutosForm(null);
    }

    private void handleEditarProduto(Produtos produto) {
        showProdutosForm(produto);
    }

    private void handleApagarProduto(Produtos produto) {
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
                "Essa ação não pode ser desfeita. Isso irá apagar permanentemente o produto " + produto.getNome() + ".",
                "Apagar",
                () -> {
                    try {
                        produtosService.deleteProdutos(produto.getId());
                        loadProdutos(); // Refresh the list after deletion
                        RootController.showAlert("Sucesso", "Produto apagado com sucesso!", AlertaController.AlertType.SUCCESS, null);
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

    private void showProdutosForm(Produtos produto) {
         try {
            FXMLLoader loader;
            Parent form;
            Object controller;

            overlay = new VBox(); // Use class-level overlay

            if (produto == null) {
                loader = new FXMLLoader(getClass().getResource("/com/example/view/produtos/add.fxml"));
                form = loader.load();
                AddProdutosController addController = loader.getController();
                controller = addController;
                addController.setCloseHandler(() -> rootStackPane.getChildren().remove(overlay));
                addController.setSaveHandler(f -> {
                    loadProdutos(); // Refresh the list after add
                    rootStackPane.getChildren().remove(overlay);
                });
            } else {
                loader = new FXMLLoader(getClass().getResource("/com/example/view/produtos/edit.fxml"));
                form = loader.load();
                EditProdutosController editController = loader.getController();
                controller = editController;
                editController.setProduto(produto);
                editController.setCloseHandler(() -> rootStackPane.getChildren().remove(overlay));
                editController.setSaveHandler(f -> {
                    loadProdutos(); // Refresh the list after edit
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