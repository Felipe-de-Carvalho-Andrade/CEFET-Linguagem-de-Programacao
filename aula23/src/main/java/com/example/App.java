package com.example;
import com.example.Item.*;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;

import java.util.Random;

public class App extends Application {
    public static void main(String[] args) throws Exception {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        int[] tamanhos = {1000, 2000, 3000, 4000, 5000, 6000, 7000, 8000, 9000};

        // Nos trechos abaixo são criados os eixos dos gráficos e os gráficos em forma de barra
        // Por fim, os gráficos são configurados com os títulos e rótulos
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxisComparacoes = new NumberAxis();
        NumberAxis yAxisTempo = new NumberAxis();

        BarChart<String, Number> comparacoesChart = new BarChart<>(xAxis, yAxisComparacoes);
        BarChart<String, Number> tempoChart = new BarChart<>(xAxis, yAxisTempo);
        comparacoesChart.setTitle("Número de Comparações");
        comparacoesChart.getXAxis().setLabel("Tamanho");
        comparacoesChart.getYAxis().setLabel("Comparações");
        
        tempoChart.setTitle("Tempo Gasto (ns)");
        tempoChart.getXAxis().setLabel("Tamanho");
        tempoChart.getYAxis().setLabel("Tempo (ns)");

        /*
            - Um loop for percorre diferentes tamanhos definidos no array tamanhos.
            - Para cada tamanho, são criadas duas árvores binárias (arvoreOrdenada e arvoreAleatoria) 
            - O tempo de pesquisa é medido para ambos os tipos de árvore usando o método medirTempoPesquisa.
            - São criadas séries de dados e elas são adicionadas aos gráficos. 
        */
        for (int tamanho : tamanhos) {
            ArvoreBinaria arvoreOrdenada = criarArvoreOrdenada(tamanho);
            ArvoreBinaria arvoreAleatoria = criarArvoreAleatoria(tamanho);

            long tempoOrdenada = medirTempoPesquisa(arvoreOrdenada, new Item((tamanho + 1)));
            long tempoAleatoria = medirTempoPesquisa(arvoreAleatoria, new Item((tamanho + 1)));

            XYChart.Series<String, Number> comparacoesOrdenada = new XYChart.Series<>();
            comparacoesOrdenada.setName("Árvore Ordenada");
            comparacoesOrdenada.getData().add(new XYChart.Data<>(String.valueOf(tamanho), arvoreOrdenada.getComparacoes()));

            XYChart.Series<String, Number> comparacoesAleatoria = new XYChart.Series<>();
            comparacoesAleatoria.setName("Árvore Aleatória");
            comparacoesAleatoria.getData().add(new XYChart.Data<>(String.valueOf(tamanho), arvoreAleatoria.getComparacoes()));

            XYChart.Series<String, Number> tempoOrdenadaSeries = new XYChart.Series<>();
            tempoOrdenadaSeries.setName("Árvore Ordenada");
            tempoOrdenadaSeries.getData().add(new XYChart.Data<>(String.valueOf(tamanho), tempoOrdenada));

            XYChart.Series<String, Number> tempoAleatoriaSeries = new XYChart.Series<>();
            tempoAleatoriaSeries.setName("Árvore Aleatória");
            tempoAleatoriaSeries.getData().add(new XYChart.Data<>(String.valueOf(tamanho), tempoAleatoria));

            System.out.println("Tamanho: " + tamanho);
            System.out.println("Árvore Ordenada - Comparações: " + arvoreOrdenada.getComparacoes());
            System.out.println("Árvore Ordenada - Tempo (ns): " + tempoOrdenada);
            System.out.println("Árvore Aleatória - Comparações: " + arvoreAleatoria.getComparacoes());
            System.out.println("Árvore Aleatória - Tempo (ns): " + tempoAleatoria);

            comparacoesChart.getData().addAll(comparacoesOrdenada, comparacoesAleatoria);
            tempoChart.getData().addAll(tempoOrdenadaSeries, tempoAleatoriaSeries);
        }

        // É criada e configurada uma cena para exibir o gráfico
        Scene sceneComparacoes = new Scene(comparacoesChart, 400, 400);
        primaryStage.setTitle("Análise de Árvores Binárias - Comparações");
        primaryStage.setScene(sceneComparacoes);
        primaryStage.show();

        // É criada e configurada uma cena para exibir o gráfico
        Stage tempoStage = new Stage();
        Scene sceneTempo = new Scene(tempoChart, 400, 400);
        tempoStage.setTitle("Análise de Árvores Binárias - Tempo");
        tempoStage.setScene(sceneTempo);
        tempoStage.show();
    }
    
    /*
        - Este método cria uma árvore binária ordenada, inserindo elementos com valores aleatórios entre 0 e tamanho da árvore.
        - Cria um objeto da classe ArvoreBinaria.
        - Usa um loop para iterar de 1 até tamanho e insere cada elemento com valor aleatório na árvore usando o método insere.
        - Por fim, retorna a árvore binária criada.
    */
    private static ArvoreBinaria criarArvoreOrdenada(int tamanho) {
        ArvoreBinaria arvore = new ArvoreBinaria();

        for (int i = 1; i <= tamanho; i++) 
            arvore.insere(new Item(i));
        return arvore;
    }

    /*
        - Este método cria uma árvore binária aleatória, inserindo elementos com valores aleatórios entre 0 e tamanho * 10 na árvore.
        - Cria um objeto da classe ArvoreBinaria.
        - Usa um loop para iterar de 1 até tamanho e insere cada elemento com valor aleatório na árvore usando o método insere 
        - Por fim, retorna a árvore binária criada.
    */
    private static ArvoreBinaria criarArvoreAleatoria(int tamanho) {
        ArvoreBinaria arvore = new ArvoreBinaria();
        Random random = new Random();

        for (int i = 1; i <= tamanho; i++) 
            arvore.insere(new Item(random.nextInt(tamanho * 10)));
        return arvore;
    }

    // Este método mede o tempo de pesquisa na árvore binária para um elemento específico.
    private static long medirTempoPesquisa(ArvoreBinaria arvore, Item elemento) {
        long inicio = System.nanoTime();
        arvore.pesquisa(elemento);
        long fim = System.nanoTime();
        
        return fim - inicio;
    }
}