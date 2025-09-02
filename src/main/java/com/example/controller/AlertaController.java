package com.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class AlertaController {

    @FXML
    private VBox alertContainer;
    @FXML
    private Label titleLabel;
    @FXML
    private Label messageLabel;

    private Runnable okCallback;
    private StackPane rootStackPane;

    public enum AlertType {
        SUCCESS("alert-success"),
        INFO("alert-info"),
        ERROR("alert-error");

        private final String styleClass;

        AlertType(String styleClass) {
            this.styleClass = styleClass;
        }

        public String getStyleClass() {
            return styleClass;
        }
    }

    public void setAlert(String title, String message, AlertType type, StackPane rootStackPane) {
        this.rootStackPane = rootStackPane;
        titleLabel.setText(title);
        messageLabel.setText(message);
        alertContainer.getStyleClass().add(type.getStyleClass());
    }

    public void setOkCallback(Runnable okCallback) {
        this.okCallback = okCallback;
    }

    @FXML
    private void handleOk() {
        if (okCallback != null) {
            okCallback.run();
        }
        // Remove the alert from the rootStackPane
        if (rootStackPane != null) {
            rootStackPane.getChildren().remove(alertContainer.getParent()); // Remove the overlay VBox
        }
    }
}