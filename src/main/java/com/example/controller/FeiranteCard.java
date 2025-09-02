package com.example.controller;

import org.kordamp.ikonli.javafx.FontIcon;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import com.example.utils.MaskUtil;

public class FeiranteCard extends VBox {

    public FeiranteCard(String nome, String cgm, String telefone, String... feiras) {
        // Estilo e layout principal do card
        this.getStyleClass().add("feirante-card");
        this.setPrefWidth(350);

        // Header do Card (Ícone e Nome)
        HBox header = new HBox(10);
        header.setAlignment(Pos.CENTER_LEFT);
        Label nomeLabel = new Label(nome);
        nomeLabel.getStyleClass().add("feirante-name");
        header.getChildren().addAll(new FontIcon("fas-user"), nomeLabel);

        // Informações
        Label cgmLabel = new Label("CGM: " + MaskUtil.formatCgm(cgm));
        cgmLabel.getStyleClass().add("feirante-cgm");

        HBox contatoBox = new HBox(5);
        contatoBox.setAlignment(Pos.CENTER_LEFT);
        contatoBox.getChildren().addAll(new FontIcon("fas-phone"), new Label(MaskUtil.formatPhone(telefone)));
        contatoBox.getStyleClass().add("feirante-info");

        // Container das feiras
        HBox feirasContainer = new HBox(5);
        feirasContainer.setAlignment(Pos.CENTER_LEFT);
        feirasContainer.getStyleClass().add("feiras-container");

        HBox feirasBox = new HBox(5); // Box para as tags
        for (String feira : feiras) {
            Label feiraTag = new Label(feira);
            feiraTag.getStyleClass().add("feira-tag");
            feirasBox.getChildren().add(feiraTag);
        }
        feirasContainer.getChildren().addAll(new FontIcon("fas-map-marker-alt"), feirasBox);


        // Botão de Contato
        Button contatoButton = new Button("Contatar");
        contatoButton.setGraphic(new FontIcon("fas-phone"));
        contatoButton.getStyleClass().add("contact-button");
        contatoButton.setMaxWidth(Double.MAX_VALUE);
        contatoButton.setOnAction( e -> {
            /*try {
                String cleanedContato = telefone.replaceAll("[^0-9]", ""); // Remove non-digits

                String url = "https://wa.me/55" + cleanedContato;

                if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                    Desktop.getDesktop().browse(new URI(url));
                }
            } catch (URISyntaxException | IOException ex) {
                ex.printStackTrace(); // Log the exception
            }*/
        });


        // Adicionar todos os elementos ao VBox (card)
        this.getChildren().addAll(header, cgmLabel, contatoBox, feirasContainer, contatoButton);
    }
}