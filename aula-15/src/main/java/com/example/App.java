package com.example;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    public static void main(String[] args) {
        // Método principal que inicia a aplicação JavaFX
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        try {
            // Cria um objeto FXMLLoader para carregar o arquivo FXML (interface gráfica)
            FXMLLoader loader = new FXMLLoader(getClass().getResource("telaPrincipal.fxml"));
            Scene tela = new Scene(loader.load()); // Cria uma cena (Scene) com base no conteúdo carregado pelo FXMLLoader
            
            primaryStage.setTitle("Leitura do Arquivo CSV"); // Configura o título da janela principal
            primaryStage.setScene(tela); // Define a cena recém-criada como a cena da janela principal        
            primaryStage.show(); // Exibe a janela principal
        } catch (IOException e) {
            // Trata exceções de entrada/saída (IOException) imprimindo o stack trace
            e.printStackTrace();
        }
    }
}
