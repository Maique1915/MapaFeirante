package com.example.controller;

import org.kordamp.ikonli.javafx.FontIcon;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.animation.PauseTransition;
import javafx.util.Duration;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class FeiranteCard extends VBox {

    public FeiranteCard(String nome, long cgm, String telefone, String... bancasInfo) {
        // Estilo e layout principal do card
        this.getStyleClass().add("card"); // Usar a classe 'card' já definida no styles.css
        this.setPrefWidth(350);
        this.setSpacing(5); // Espaçamento entre os elementos do card
        this.setPadding(new javafx.geometry.Insets(15)); // Padding interno do card

        // Nome do Feirante e CGM
        VBox nameCgmVBox = new VBox(2); // Use VBox to stack name and CGM
        nameCgmVBox.setAlignment(Pos.CENTER_LEFT);
        
        HBox nameBox = new HBox(5); // HBox for icon and name
        nameBox.setAlignment(Pos.CENTER_LEFT);
        FontIcon userIcon = new FontIcon("fas-user");
        userIcon.getStyleClass().add("feirante-card-icon"); // Nova classe para ícones do card
        Label nomeLabel = new Label(nome);
        nomeLabel.getStyleClass().add("feirante-card-name"); // Nova classe para nome do feirante
        nomeLabel.setWrapText(true); // Add this line for line breaks
        addCopyOnDoubleClick(nomeLabel); // Add this line
        nameBox.getChildren().addAll(userIcon, nomeLabel);

        Label cgmLabel = new Label("CGM: " + cgm);
        cgmLabel.getStyleClass().add("feirante-card-cgm"); // Nova classe para CGM
        addCopyOnDoubleClick(cgmLabel); // Add this line
        
        nameCgmVBox.getChildren().addAll(nameBox, cgmLabel); // Add HBox and CGM label to VBox

        // Telefone
        HBox telefoneBox = new HBox(5);
        telefoneBox.setAlignment(Pos.CENTER_LEFT);
        FontIcon phoneIcon = new FontIcon("fas-phone");
        phoneIcon.getStyleClass().add("feirante-card-icon");
        Label telefoneLabel = new Label(telefone);
        telefoneLabel.getStyleClass().add("feirante-card-info"); // Classe para informações gerais
        addCopyOnDoubleClick(telefoneLabel); // Add this line
        telefoneBox.getChildren().addAll(phoneIcon, telefoneLabel);

        // Bancas
        VBox bancasVBox = new VBox(5); // Usar VBox para as bancas para quebrar linha se tiver muitas
        bancasVBox.getStyleClass().add("feirante-card-bancas-container"); // Changed class name
        FontIcon locationIcon = new FontIcon("fas-map-marker-alt");
        locationIcon.getStyleClass().add("feirante-card-icon");
        
        HBox bancasHeader = new HBox(5);
        bancasHeader.setAlignment(Pos.CENTER_LEFT);
        bancasHeader.getChildren().addAll(locationIcon, new Label("Bancas:")); // Changed label
        bancasVBox.getChildren().add(bancasHeader);

        FlowPane bancasTagsFlowPane = new FlowPane(5, 5); // hgap, vgap
        // FlowPane automaticamente quebra linha
        for (String bancaInfo : bancasInfo) { // Changed loop variable
            Label bancaTag = new Label(bancaInfo); // Changed label variable
            bancaTag.getStyleClass().add("feirante-card-banca-tag"); // Changed class name
            addCopyOnDoubleClick(bancaTag); // Add this line
            bancasTagsFlowPane.getChildren().add(bancaTag);
        }
        bancasVBox.getChildren().add(bancasTagsFlowPane);

        // Adicionar todos os elementos ao VBox (card)
        this.getChildren().addAll(nameCgmVBox, telefoneBox, bancasVBox);
    }

    private void addCopyOnDoubleClick(Label label) {
        label.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                Clipboard clipboard = Clipboard.getSystemClipboard();
                ClipboardContent content = new ClipboardContent();
                
                String textToCopy = label.getText();
                if (label.getStyleClass().contains("feirante-card-cgm")) {
                    // Extract only the numerical part for CGM
                    textToCopy = textToCopy.replace("CGM: ", "");
                }

                content.putString(textToCopy);
                clipboard.setContent(content);
                System.out.println("Copied to clipboard: " + textToCopy); // For debugging

                // Add visual feedback
                label.getStyleClass().add("copied-feedback"); // Add a CSS class for feedback

                PauseTransition pause = new PauseTransition(Duration.millis(300)); // Short delay
                pause.setOnFinished(e -> label.getStyleClass().remove("copied-feedback")); // Remove class after delay
                pause.play();
            }
        });
    }
}