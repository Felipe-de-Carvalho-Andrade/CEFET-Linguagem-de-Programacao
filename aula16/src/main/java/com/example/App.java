package com.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;

public class App extends Application {
    private static final int VOLUME_MAXIMO = 60;
    private static final int VOLUME_MINIMO = 0;
    private static final int CANAL_MAXIMO = 100;
    private static final int CANAL_MINIMO = 1;

    private int volumeAtual = 10;
    private int canalAtual = 1;
    private boolean ligada = false;

    private Map<Integer, Color> canalCorMap = new HashMap<>();

    private Label volumeLabel;
    private Label canalLabel;
    private BorderPane root;
    private TextField canalField; // campo para digitar canal

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("TV Realista");

        // Preenche cores para cada canal
        preencherMapaCanalCor();

        // Labels
        volumeLabel = new Label("Volume: " + volumeAtual);
        canalLabel = new Label("Canal: " + canalAtual);

        // Botão ligar/desligar
        Button ligarButton = new Button("Ligar/Desligar");
        ligarButton.setOnAction(e -> {
            ligada = !ligada;
            atualizarTela();
        });

        // Campo para digitar canal
        canalField = new TextField();
        canalField.setPromptText("Digite o canal");

        // Botão OK para confirmar canal
        Button okButton = new Button("OK");
        okButton.setOnAction(e -> {
            if (ligada) {
                try {
                    int canalDesejado = Integer.parseInt(canalField.getText());
                    if (canalDesejado >= CANAL_MINIMO && canalDesejado <= CANAL_MAXIMO) {
                        canalAtual = canalDesejado;
                        canalLabel.setText("Canal: " + canalAtual);
                        atualizarTela();
                        canalField.clear();
                    } else {
                        exibirAlerta("Canal inválido", "Digite um canal entre " + CANAL_MINIMO + " e " + CANAL_MAXIMO);
                    }
                } catch (NumberFormatException ex) {
                    exibirAlerta("Erro", "Digite um número válido.");
                }
            }
        });

        // Botões numéricos 0-9
        HBox botoesNumericos = new HBox(5);
        botoesNumericos.setAlignment(Pos.CENTER);
        for (int i = 0; i <= 9; i++) {
            int numero = i;
            Button btn = new Button(String.valueOf(numero));
            btn.setOnAction(e -> {
                if (ligada) {
                    canalField.appendText(String.valueOf(numero));
                }
            });
            botoesNumericos.getChildren().add(btn);
        }

        // Botões de volume
        Button maisVolume = new Button("Volume +");
        maisVolume.setOnAction(e -> {
            if (ligada && volumeAtual < VOLUME_MAXIMO) {
                volumeAtual++;
                volumeLabel.setText("Volume: " + volumeAtual);
            }
        });

        Button menosVolume = new Button("Volume -");
        menosVolume.setOnAction(e -> {
            if (ligada && volumeAtual > VOLUME_MINIMO) {
                volumeAtual--;
                volumeLabel.setText("Volume: " + volumeAtual);
            }
        });

        // Botões Canal + e Canal -
        Button canalMais = new Button("Canal +");
        canalMais.setOnAction(e -> {
            if (ligada && canalAtual < CANAL_MAXIMO) {
                canalAtual++;
                canalLabel.setText("Canal: " + canalAtual);
                atualizarTela();
            }
        });

        Button canalMenos = new Button("Canal -");
        canalMenos.setOnAction(e -> {
            if (ligada && canalAtual > CANAL_MINIMO) {
                canalAtual--;
                canalLabel.setText("Canal: " + canalAtual);
                atualizarTela();
            }
        });

        // Layouts
        HBox topBox = new HBox(10, ligarButton, volumeLabel, canalLabel);
        topBox.setAlignment(Pos.CENTER);

        HBox canalInputBox = new HBox(5, canalField, okButton);
        canalInputBox.setAlignment(Pos.CENTER);

        HBox volumeBox = new HBox(10, maisVolume, menosVolume);
        volumeBox.setAlignment(Pos.CENTER);

        HBox canalBox = new HBox(10, canalMais, canalMenos);
        canalBox.setAlignment(Pos.CENTER);

        VBox bottomBox = new VBox(10, botoesNumericos, canalInputBox, volumeBox, canalBox);
        bottomBox.setAlignment(Pos.CENTER);

        root = new BorderPane();
        root.setTop(topBox);
        root.setCenter(bottomBox);

        Scene scene = new Scene(root, 450, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void preencherMapaCanalCor() {
        for (int i = 1; i <= CANAL_MAXIMO; i++) {
            canalCorMap.put(i, Color.color(Math.random(), Math.random(), Math.random()));
        }
    }

    private void atualizarTela() {
        if (ligada) {
            Color cor = canalCorMap.getOrDefault(canalAtual, Color.BLACK);
            root.setBackground(new Background(new BackgroundFill(cor, null, null)));
        } else {
            root.setBackground(Background.EMPTY);
        }
    }

    private void exibirAlerta(String titulo, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}