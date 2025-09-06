package com.example.controller.feirantes;

import java.io.IOException;

import org.kordamp.ikonli.javafx.FontIcon;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.controller.ConfirmacaoController;
import com.example.model.Feirante;
import com.example.service.FeiranteService;
import com.example.utils.MaskUtil;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class GerenciarFeirantesController {

    @FXML
    private StackPane rootStackPane;
    private VBox overlay;
    @FXML
    private TableView<Feirante> tableView;
    @FXML
    private TableColumn<Feirante, String> idColumn;
    @FXML
    private TableColumn<Feirante, String> nomeColumn;
    @FXML
    private TableColumn<Feirante, String> telefoneColumn;
    @FXML
    private TableColumn<Feirante, String> donoColumn;
    @FXML
    private TableColumn<Feirante, Void> acoesColumn;

    @FXML
    private Button firstPageButton;
    @FXML
    private Button prevPageButton;
    @FXML
    private Label pageInfoLabel;
    @FXML
    private Button nextPageButton;
    @FXML
    private Button lastPageButton;

    private final ObservableList<Feirante> feirantes = FXCollections.observableArrayList();
    private final ObservableList<Feirante> tableData = FXCollections.observableArrayList();
    private int currentPage = 0;
    private final int pageSize = 15;
    private FeiranteService feiranteService = new FeiranteService();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(String.valueOf(cellData.getValue().getCgm())));

        nomeColumn.setCellValueFactory(cellData -> cellData.getValue().nomeProperty());
        nomeColumn.setCellFactory(tc -> new TableCell<Feirante, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : MaskUtil.formatUppercase(item));
            }
        });

        telefoneColumn.setCellValueFactory(cellData -> cellData.getValue().contatoProperty());
        telefoneColumn.setCellFactory(tc -> new TableCell<Feirante, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : MaskUtil.formatPhone(item));
            }
        });

        donoColumn.setCellValueFactory(cellData -> cellData.getValue().donoNumeroProperty());
        donoColumn.setCellFactory(tc -> new TableCell<Feirante, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : MaskUtil.formatUppercase(item));
            }
        });

        addActionsToTable();

        tableView.setItems(tableData);
        loadFeirantes();
        updateTableView();
    }

    private void loadFeirantes() {
        feirantes.clear();
        feirantes.addAll(feiranteService.getAllFeirantes());
        currentPage = 0; // Reset to first page
        updateTableView();
    }

    @FXML
    private void handleFirstPage() {
        currentPage = 0;
        updateTableView();
    }

    @FXML
    private void handlePrevPage() {
        if (currentPage > 0) {
            currentPage--;
            updateTableView();
        }
    }

    @FXML
    private void handleNextPage() {
        int totalPages = (int) Math.ceil((double) feirantes.size() / pageSize);
        if (currentPage < totalPages - 1) {
            currentPage++;
            updateTableView();
        }
    }

    @FXML
    private void handleLastPage() {
        int totalPages = (int) Math.ceil((double) feirantes.size() / pageSize);
        currentPage = totalPages - 1;
        updateTableView();
    }

    private void updateTableView() {
        int totalItems = feirantes.size();
        int totalPages = (int) Math.ceil((double) totalItems / pageSize);
        if (totalPages == 0) totalPages = 1;

        int fromIndex = currentPage * pageSize;
        int toIndex = Math.min(fromIndex + pageSize, totalItems);

        tableData.clear();
        if (fromIndex < toIndex) {
            tableData.addAll(feirantes.subList(fromIndex, toIndex));
        }

        pageInfoLabel.setText("Página " + (currentPage + 1) + " de " + totalPages);
        firstPageButton.setDisable(currentPage == 0);
        prevPageButton.setDisable(currentPage == 0);
        nextPageButton.setDisable(currentPage >= totalPages - 1);
        lastPageButton.setDisable(currentPage >= totalPages - 1);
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
                    Feirante feirante = getTableView().getItems().get(getIndex());
                    handleEditarFeirante(feirante);
                });

                apagarItem.setOnAction(event -> {
                    Feirante feirante = getTableView().getItems().get(getIndex());
                    handleApagarFeirante(feirante);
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
    private void handleAdicionarFeirante() {
        showFeiranteForm(null);
    }

    private void handleEditarFeirante(Feirante feirante) {
        showFeiranteForm(feirante);
    }

    private void handleApagarFeirante(Feirante feirante) {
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
                "Essa ação não pode ser desfeita. Isso irá apagar permanentemente o feirante " + feirante.getNome() + " (ID: " + feirante.getId() + ").",
                "Apagar",
                () -> {
                    try {
                        feiranteService.deleteFeirante(feirante.getId());
                        loadFeirantes(); // Refresh the list after deletion
                        RootController.showAlert("Sucesso", "Feirante apagado com sucesso!", AlertaController.AlertType.SUCCESS, null);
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

    private void showFeiranteForm(Feirante feirante) {
         try {
            FXMLLoader loader;
            Parent form;
            Object controller;

            if (feirante == null) {
                loader = new FXMLLoader(getClass().getResource("/com/example/view/feirantes/add.fxml"));
                form = loader.load();
                AddFeiranteController addController = loader.getController();
                controller = addController;
                addController.setCloseHandler(() -> rootStackPane.getChildren().remove(overlay));
                addController.setSaveHandler(f -> {
                    loadFeirantes(); // Refresh the list after add
                    // Do NOT close the overlay here
                });
            } else {
                loader = new FXMLLoader(getClass().getResource("/com/example/view/feirantes/edit.fxml"));
                form = loader.load();
                EditFeiranteController editController = loader.getController();
                controller = editController;
                editController.setFeirante(feirante);
                editController.setCloseHandler(() -> rootStackPane.getChildren().remove(overlay));
                editController.setSaveHandler(f -> {
                    loadFeirantes(); // Refresh the list after edit
                    rootStackPane.getChildren().remove(overlay);
                });
            }
            
            overlay = new VBox();
            overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5);");
            overlay.setAlignment(Pos.CENTER);
            overlay.getChildren().add(form);
            
            rootStackPane.getChildren().add(overlay);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}