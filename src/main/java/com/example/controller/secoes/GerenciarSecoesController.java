package com.example.controller.secoes;

import java.io.IOException;

import org.kordamp.ikonli.javafx.FontIcon;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.controller.ConfirmacaoController;
import com.example.model.Secoes;
import com.example.service.SecoesService;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class GerenciarSecoesController {

    @FXML
    private StackPane rootStackPane;
    private VBox overlay;
    @FXML
    private TableView<Secoes> tableView;
    @FXML
    private TableColumn<Secoes, Integer> idColumn;
    @FXML
    private TableColumn<Secoes, String> nomeColumn;
    @FXML
    private TableColumn<Secoes, Void> acoesColumn;

    private final ObservableList<Secoes> secoes = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getId()));
        nomeColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNome()));

        tableView.setItems(secoes);

        addActionsToTable();
        loadSecoes();
    }

    private void loadSecoes() {
        secoes.clear();
        secoes.addAll(SecoesService.getAllSecoes());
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
                    Secoes secao = getTableView().getItems().get(getIndex());
                    handleEditarSecao(secao);
                });

                apagarItem.setOnAction(event -> {
                    Secoes secao = getTableView().getItems().get(getIndex());
                    handleApagarSecao(secao);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                }
                else {
                    HBox box = new HBox(menuButton);
                    box.setAlignment(Pos.CENTER);
                    setGraphic(box);
                }
            }
        });
    }

    @FXML
    private void handleAdicionarSecao() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/view/secoes/add.fxml"));
            VBox form = loader.load();
            AddSecoesController addController = loader.getController();

            overlay = new VBox();
            overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5);");
            overlay.setAlignment(javafx.geometry.Pos.CENTER);
            overlay.getChildren().add(form);
            
            rootStackPane.getChildren().add(overlay);

            addController.setCloseHandler(() -> {
                rootStackPane.getChildren().remove(overlay);
            });
            addController.setSaveHandler(secao -> {
                loadSecoes(); // Refresh the list after addition
                rootStackPane.getChildren().remove(overlay);
            });

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleEditarSecao(Secoes secao) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/view/secoes/edit.fxml"));
            VBox form = loader.load();
            EditSecoesController editController = loader.getController();
            editController.setSecoes(secao);

            overlay = new VBox();
            overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5);");
            overlay.setAlignment(Pos.CENTER);
            overlay.getChildren().add(form);
            
            rootStackPane.getChildren().add(overlay);

            editController.setCloseHandler(() -> {
                rootStackPane.getChildren().remove(overlay);
            });
            editController.setSaveHandler(updatedSecao -> {
                loadSecoes(); // Refresh the list after edit
                rootStackPane.getChildren().remove(overlay);
            });

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleApagarSecao(Secoes secao) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/view/confirmacao.fxml"));
            VBox confirmDialog = loader.load();
            ConfirmacaoController confirmacaoController = loader.getController();

            overlay = new VBox();
            overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5);");
            overlay.setAlignment(Pos.CENTER);
            overlay.getChildren().add(confirmDialog);
            
            rootStackPane.getChildren().add(overlay);

            confirmacaoController.setDialog(
                "Confirmar Exclusão",
                "Essa ação não pode ser desfeita. Isso irá apagar permanentemente a seção " + secao.getNome() + ".",
                "Apagar",
                () -> {
                    try {
                        SecoesService.deleteSecoes(secao.getId());
                        loadSecoes(); // Refresh the list after deletion
                        RootController.showAlert("Sucesso", "Seção apagada com sucesso!", AlertaController.AlertType.SUCCESS, null);
                        rootStackPane.getChildren().remove(overlay);
                    } catch (Exception e) {
                        RootController.showAlert("Erro ao Apagar", e.getMessage(), AlertaController.AlertType.ERROR, null);
                    }
                },
                () -> {
                    rootStackPane.getChildren().remove(overlay);
                }
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}