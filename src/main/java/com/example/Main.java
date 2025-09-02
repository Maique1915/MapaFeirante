package com.example;

import com.example.dao.BancasDAO;
import com.example.dao.FeiranteDAO;
import com.example.dao.FeiranteFeiraDAO;
import com.example.dao.FeiranteProdutoDAO;
import com.example.dao.FeirasDAO;
import com.example.dao.ProdutosDAO;
import com.example.dao.SecoesDAO;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        // Initialize DAOs to ensure tables are created
        new BancasDAO();
        new FeiranteDAO();
        new FeiranteFeiraDAO();
        new FeiranteProdutoDAO();
        new FeirasDAO();
        new ProdutosDAO();
        new SecoesDAO();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("app/root.fxml"));
        Parent root = loader.load();
        primaryStage.setTitle("MarketMind");
        primaryStage.setScene(new Scene(root, 1366, 768));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}