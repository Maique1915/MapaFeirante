package com.example.controller.bancas;

import java.io.IOException;

import org.kordamp.ikonli.javafx.FontIcon;

import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.controller.ConfirmacaoController;
import com.example.model.Bancas;
import com.example.model.Feiras;
import com.example.model.Secoes;
import com.example.service.BancasService;
import com.example.service.FeirasService;
import com.example.service.SecoesService;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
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
    private TableColumn<Bancas, String> secaoIdColumn;
    @FXML
    private TableColumn<Bancas, String> feiraIdColumn;
    @FXML
    private TableColumn<Bancas, Void> acoesColumn;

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

    private final ObservableList<Bancas> masterData = FXCollections.observableArrayList();
    private final ObservableList<Bancas> tableData = FXCollections.observableArrayList();
    private int currentPage = 0;
    private final int pageSize = 15;

    @FXML
    public void initialize() {
        setupTableColumns();
        addActionsToTable();
        tableView.setItems(tableData);
        tableView.setPlaceholder(new Label("Nenhuma banca encontrada."));
        loadBancas();
    }

    private void setupTableColumns() {
        idColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getId()));
        numeroColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getNumero()));
        
        secaoIdColumn.setCellValueFactory(cellData -> {
            int secaoId = cellData.getValue().getSecao_id();
            Secoes secao = SecoesService.getSecoesById(secaoId);
            return new javafx.beans.property.SimpleStringProperty(secao != null ? secao.getNome() : "N/A");
        });
        feiraIdColumn.setCellValueFactory(cellData -> {
            int feiraId = cellData.getValue().getFeira_id();
            Feiras feira = FeirasService.getFeirasById(feiraId);
            return new javafx.beans.property.SimpleStringProperty(feira != null ? feira.getNome() : "N/A");
        });
    }

    private void updateTableView() {
        int totalItems = masterData.size();
        int totalPages = (int) Math.ceil((double) totalItems / pageSize);
        if (totalPages == 0) totalPages = 1;

        int fromIndex = currentPage * pageSize;
        int toIndex = Math.min(fromIndex + pageSize, totalItems);

        tableData.clear();
        if (fromIndex < toIndex) {
            tableData.addAll(masterData.subList(fromIndex, toIndex));
        }

        pageInfoLabel.setText("Página " + (currentPage + 1) + " de " + totalPages);
        firstPageButton.setDisable(currentPage == 0);
        prevPageButton.setDisable(currentPage == 0);
        nextPageButton.setDisable(currentPage >= totalPages - 1);
        lastPageButton.setDisable(currentPage >= totalPages - 1);
    }

    private void addActionsToTable() {
        acoesColumn.setCellFactory(param -> new TableCell<>() {
            private final Button editarButton = new Button();
            private final Button apagarButton = new Button();

            {
                FontIcon editIcon = new FontIcon("fas-pencil-alt");
                editIcon.setStyle("-fx-fill: #557133;");
                editarButton.setGraphic(editIcon);
                editarButton.setStyle("-fx-background-color: #D4E4B9; -fx-text-fill: #557133; -fx-border-color: #557133; -fx-border-radius: 5; -fx-background-radius: 5; -fx-padding: 5 10;");

                FontIcon deleteIcon = new FontIcon("fas-trash-alt");
                deleteIcon.setStyle("-fx-fill: #B22222;");
                apagarButton.setGraphic(deleteIcon);
                apagarButton.setStyle("-fx-background-color: #F0D4D4; -fx-text-fill: #B22222; -fx-border-color: #B22222; -fx-border-radius: 5; -fx-background-radius: 5; -fx-padding: 5 10;");

                editarButton.setOnAction(event -> {
                    Bancas banca = getTableView().getItems().get(getIndex());
                    handleEditarBanca(banca);
                });

                apagarButton.setOnAction(event -> {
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
                    HBox box = new HBox(5, editarButton, apagarButton);
                    box.setAlignment(Pos.CENTER);
                    setGraphic(box);
                }
            }
        });
    }

    private void loadBancas() {
        masterData.clear();
        masterData.addAll(BancasService.getAll());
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
        int totalPages = (int) Math.ceil((double) masterData.size() / pageSize);
        if (currentPage < totalPages - 1) {
            currentPage++;
            updateTableView();
        }
    }

    @FXML
    private void handleLastPage() {
        int totalPages = (int) Math.ceil((double) masterData.size() / pageSize);
        currentPage = totalPages - 1;
        updateTableView();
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
                "Essa ação não pode ser desfeita. Isso irá apagar permanentemente a banca " + banca.getNumero() + ".",
                "Apagar",
                () -> {
                    try {
                        BancasService.deleteBancas(banca.getId());
                        loadBancas(); // Refresh the list after deletion
                        RootController.showAlert("Sucesso", "Banca apagada com sucesso!", AlertaController.AlertType.SUCCESS, null);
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
