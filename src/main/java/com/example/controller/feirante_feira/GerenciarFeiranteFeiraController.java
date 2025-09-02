package com.example.controller.feirante_feira;

import java.io.IOException;

import org.kordamp.ikonli.javafx.FontIcon;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.controller.ConfirmacaoController;
import com.example.controller.feirante_feira.AddFeiranteFeiraController;
import com.example.controller.feirante_feira.EditFeiranteFeiraController;
import com.example.model.FeiranteFeira;
import com.example.service.FeiranteFeiraService;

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

public class GerenciarFeiranteFeiraController {

    @FXML
    private StackPane rootStackPane;
    private VBox overlay;
    @FXML
    private TableView<FeiranteFeira> tableView;
    @FXML
    private TableColumn<FeiranteFeira, Integer> idFeiranteFeiraColumn;
    @FXML
    private TableColumn<FeiranteFeira, Integer> idFeiranteColumn;
    @FXML
    private TableColumn<FeiranteFeira, Integer> idFeiraColumn;
    @FXML
    private TableColumn<FeiranteFeira, Void> acoesColumn;

    private final ObservableList<FeiranteFeira> feiranteFeiras = FXCollections.observableArrayList();
    private FeiranteFeiraService feiranteFeiraService = new FeiranteFeiraService();

    @FXML
    public void initialize() {
        // Initialize columns and load data here
        // For now, just a placeholder
        System.out.println("GerenciarFeiranteFeiraController initialized.");
        idFeiranteFeiraColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getIdFeiranteFeira()));
        idFeiranteColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getIdFeirante()));
        idFeiraColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getIdFeira()));

        addActionsToTable();

        loadFeiranteFeiras();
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
                    FeiranteFeira feiranteFeira = getTableView().getItems().get(getIndex());
                    handleEditarFeiranteFeira(feiranteFeira);
                });

                apagarItem.setOnAction(event -> {
                    FeiranteFeira feiranteFeira = getTableView().getItems().get(getIndex());
                    handleApagarFeiranteFeira(feiranteFeira);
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

    private void loadFeiranteFeiras() {
        feiranteFeiras.clear();
        feiranteFeiras.addAll(feiranteFeiraService.getAllFeiranteFeiras());
    }

    @FXML
    private void handleAdicionarFeiranteFeira() {
        showFeiranteFeiraForm(null);
    }

    private void handleEditarFeiranteFeira(FeiranteFeira feiranteFeira) {
        showFeiranteFeiraForm(feiranteFeira);
    }

    private void handleApagarFeiranteFeira(FeiranteFeira feiranteFeira) {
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
                "Essa ação não pode ser desfeita. Isso irá apagar permanentemente a associação " + feiranteFeira.getIdFeiranteFeira() + ".",
                "Apagar",
                () -> {
                    try {
                        feiranteFeiraService.deleteFeiranteFeira(feiranteFeira.getIdFeiranteFeira());
                        loadFeiranteFeiras(); // Refresh the list after deletion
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

    private void showFeiranteFeiraForm(FeiranteFeira feiranteFeira) {
         try {
            FXMLLoader loader;
            Parent form;
            Object controller;

            overlay = new VBox(); // Use class-level overlay

            if (feiranteFeira == null) {
                loader = new FXMLLoader(getClass().getResource("/com/example/view/feirante_feira/add.fxml"));
                form = loader.load();
                AddFeiranteFeiraController addController = loader.getController();
                controller = addController;
                addController.setCloseHandler(() -> rootStackPane.getChildren().remove(overlay));
                addController.setSaveHandler(f -> {
                    loadFeiranteFeiras(); // Refresh the list after add
                    rootStackPane.getChildren().remove(overlay);
                });
            } else {
                loader = new FXMLLoader(getClass().getResource("/com/example/view/feirante_feira/edit.fxml"));
                form = loader.load();
                EditFeiranteFeiraController editController = loader.getController();
                controller = editController;
                editController.setFeiranteFeira(feiranteFeira);
                editController.setCloseHandler(() -> rootStackPane.getChildren().remove(overlay));
                editController.setSaveHandler(f -> {
                    loadFeiranteFeiras(); // Refresh the list after edit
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