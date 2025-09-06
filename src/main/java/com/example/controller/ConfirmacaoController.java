package com.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ConfirmacaoController {

    @FXML
    private Label titleLabel;
    @FXML
    private Label messageLabel;
    @FXML
    private Button cancelButton;
    @FXML
    private Button confirmButton;

    private Runnable confirmAction;
    private Runnable cancelAction;

    public void setDialog(String title, String message, String confirmButtonText, Runnable confirmAction, Runnable cancelAction) {
        titleLabel.setText(title);
        messageLabel.setText(message);
        confirmButton.setText(confirmButtonText);
        this.confirmAction = confirmAction;
        this.cancelAction = cancelAction;
    }

    @FXML
    private void handleConfirm() {
        if (confirmAction != null) {
            confirmAction.run();
        }
    }

    @FXML
    private void handleCancel() {
        if (cancelAction != null) {
            cancelAction.run();
        }
    }
}
