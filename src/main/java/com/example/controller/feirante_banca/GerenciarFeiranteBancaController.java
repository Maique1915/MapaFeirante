package com.example.controller.feirante_banca;

import com.example.model.FeiranteBancaView;
import com.example.service.FeiranteBancaService;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Callback;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.kordamp.ikonli.javafx.FontIcon;
import com.example.app.RootController;
import com.example.controller.AlertaController;
import com.example.controller.ConfirmacaoController;

import java.io.IOException;
import java.util.List;

public class GerenciarFeiranteBancaController {

    @FXML
    private StackPane rootStackPane;
    private VBox overlay;
    @FXML
    private TableView<FeiranteBancaView> tableView;
    @FXML
    private TableColumn<FeiranteBancaView, String> feiranteColumn;
    @FXML
    private TableColumn<FeiranteBancaView, String> bancaColumn;
    @FXML
    private TableColumn<FeiranteBancaView, Void> acoesColumn;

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

    private final ObservableList<FeiranteBancaView> masterData = FXCollections.observableArrayList();
    private final ObservableList<FeiranteBancaView> tableData = FXCollections.observableArrayList();
    private int currentPage = 0;
    private final int pageSize = 15;

    @FXML
    private TableColumn<FeiranteBancaView, String> idColumn;

    public void initialize() {
        idColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCompositeId()));
        feiranteColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFeirante().getNome()));
        bancaColumn.setCellValueFactory(cellData -> {
            FeiranteBancaView view = cellData.getValue();
            String feiraNome = view.getFeira() != null ? view.getFeira().getNome() : "N/A";
            String secaoNome = view.getSecao() != null ? view.getSecao().getNome() : "N/A";
            return new SimpleStringProperty(
                "Nº " + view.getBanca().getNumero() +
                " (" + feiraNome + " - " + secaoNome + ")"
            );
        });

        addDeleteButtonToTable();
        tableView.setItems(tableData);
        tableView.setPlaceholder(new Label("Nenhuma atribuição encontrada."));
        loadFeiranteBancaData();
    }

    private void loadFeiranteBancaData() {
        masterData.clear();
        List<FeiranteBancaView> associations = FeiranteBancaService.getAllForView();
        if (associations != null) {
            masterData.addAll(associations);
        }
        currentPage = 0;
        updateTableView();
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

    private void addDeleteButtonToTable() {
        acoesColumn.setCellFactory(param -> new TableCell<>() {
            private final MenuButton menuButton = new MenuButton("...");
            private final MenuItem editarItem = new MenuItem("Editar");
            private final MenuItem apagarItem = new MenuItem("Remover");

            {
                editarItem.setGraphic(new FontIcon("fas-pencil-alt"));
                apagarItem.setGraphic(new FontIcon("fas-trash-alt"));
                menuButton.getItems().addAll(editarItem, apagarItem);

                editarItem.setOnAction(event -> {
                    FeiranteBancaView data = getTableView().getItems().get(getIndex());
                    handleEditarFeiranteBanca(data);
                });

                apagarItem.setOnAction(event -> {
                    FeiranteBancaView data = getTableView().getItems().get(getIndex());
                    handleApagarFeiranteBanca(data);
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
    private void handleAdicionarFeiranteBanca() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/view/feirante_banca/add.fxml"));
            Parent root = loader.load();

            AddFeiranteBancaController controller = (AddFeiranteBancaController) loader.getController();
            controller.setOnSave(this::loadFeiranteBancaData);
            controller.setCloseHandler(() -> rootStackPane.getChildren().remove(overlay));

            overlay = new VBox();
            overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5);");
            overlay.setAlignment(Pos.CENTER);
            overlay.getChildren().add(root);
            
            rootStackPane.getChildren().add(overlay);
        } catch (IOException e) {
            e.printStackTrace();
        }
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

    private void handleEditarFeiranteBanca(FeiranteBancaView feiranteBanca) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/view/feirante_banca/edit.fxml"));
            Parent form = loader.load();

            EditFeiranteBancaController controller = (EditFeiranteBancaController) loader.getController();
            controller.setFeiranteBanca(feiranteBanca);
            controller.setOnSave(this::loadFeiranteBancaData);
            controller.setCloseHandler(() -> rootStackPane.getChildren().remove(overlay));

            overlay = new VBox();
            overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5);");
            overlay.setAlignment(Pos.CENTER);
            overlay.getChildren().add(form);
            
            rootStackPane.getChildren().add(overlay);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleApagarFeiranteBanca(FeiranteBancaView feiranteBanca) {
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
                "Essa ação não pode ser desfeita. Isso irá apagar permanentemente a associação do feirante " + feiranteBanca.getFeirante().getNome() + " com a banca " + feiranteBanca.getBanca().getNumero() + ".",
                "Apagar",
                () -> {
                    try {
                        FeiranteBancaService.removeFeiranteFromBanca(feiranteBanca.getFeirante().getId(), feiranteBanca.getBanca().getId());
                        loadFeiranteBancaData(); // Refresh the list after deletion
                        RootController.showAlert("Sucesso", "Associação apagada com sucesso!", AlertaController.AlertType.SUCCESS, null);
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
}