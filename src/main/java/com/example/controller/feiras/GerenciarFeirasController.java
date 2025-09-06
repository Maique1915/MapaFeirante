package com.example.controller.feiras;

import java.io.IOException;

import org.kordamp.ikonli.javafx.FontIcon;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.controller.ConfirmacaoController;
import com.example.model.Feiras;
import com.example.service.FeirasService;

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

public class GerenciarFeirasController {

    @FXML
    private StackPane rootStackPane;
    private VBox overlay;
    @FXML
    private TableView<Feiras> tableView;
    @FXML
    private TableColumn<Feiras, Integer> idColumn;
    @FXML
    private TableColumn<Feiras, String> nomeColumn;
    @FXML
    private TableColumn<Feiras, Void> acoesColumn;

    private final ObservableList<Feiras> feiras = FXCollections.observableArrayList();
    private FeirasService feirasService = new FeirasService();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getId()));
        nomeColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNome()));

        addActionsToTable();

        tableView.setItems(feiras);
        loadFeiras();
    }

    private void loadFeiras() {
        feiras.clear();
        feiras.addAll(feirasService.getAllFeiras());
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
                    Feiras feira = getTableView().getItems().get(getIndex());
                    handleEditarFeira(feira);
                });

                apagarItem.setOnAction(event -> {
                    Feiras feira = getTableView().getItems().get(getIndex());
                    handleApagarFeira(feira);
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

    @FXML
    private void handleAdicionarFeira() {
        showFeirasForm(null);
    }

    private void handleEditarFeira(Feiras feira) {
        showFeirasForm(feira);
    }

    private void handleApagarFeira(Feiras feira) {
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
                "Essa ação não pode ser desfeita. Isso irá apagar permanentemente a feira " + feira.getNome() + ".",
                "Apagar",
                () -> {
                    try {
                        feirasService.deleteFeiras(feira.getId());
                        loadFeiras(); // Refresh the list after deletion
                        RootController.showAlert("Sucesso", "Feira apagada com sucesso!", AlertaController.AlertType.SUCCESS, null);
                    } catch (Exception e) {
                        RootController.showAlert("Erro ao Apagar", e.getMessage(), AlertaController.AlertType.ERROR, null);
                    }
                    rootStackPane.getChildren().remove(overlay);
                },
                () -> {
                    rootStackPane.getChildren().remove(overlay);
                }
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showFeirasForm(Feiras feira) {
         try {
            FXMLLoader loader;
            Parent form;
            Object controller;

            overlay = new VBox(); // Use class-level overlay

            if (feira == null) {
                loader = new FXMLLoader(getClass().getResource("/com/example/view/feiras/add.fxml"));
                form = loader.load();
                AddFeirasController addController = loader.getController();
                controller = addController;
                addController.setCloseHandler(() -> rootStackPane.getChildren().remove(overlay));
                addController.setSaveHandler(f -> {
                    loadFeiras(); // Refresh the list after add
                    rootStackPane.getChildren().remove(overlay);
                });
            } else {
                loader = new FXMLLoader(getClass().getResource("/com/example/view/feiras/edit.fxml"));
                form = loader.load();
                EditFeirasController editController = loader.getController();
                controller = editController;
                editController.setFeira(feira);
                editController.setCloseHandler(() -> rootStackPane.getChildren().remove(overlay));
                editController.setSaveHandler(f -> {
                    loadFeiras(); // Refresh the list after edit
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