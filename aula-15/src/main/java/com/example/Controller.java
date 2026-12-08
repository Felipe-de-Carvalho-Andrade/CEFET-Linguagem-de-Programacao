package com.example;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class Controller {

    @FXML
    private Button btnClasse;

    @FXML
    private Button btnIdade;

    @FXML
    private Button btnSexo;

   // Caminho do arquivo CSV
   private final String CSV_FILE_PATH = "C:\\Users\\celso\\Documentos\\Programacao\\Java\\aula15\\src\\main\\java\\com\\example\\titanic.csv";

   // Lista para armazenar os dados do CSV
   List<String[]> dados = null;

   @FXML
   void exibirGraficoClasse(ActionEvent event) throws IOException {
       try {
           // Limpa os dados anteriores, se houver
           dados = null;
           // Carrega os dados do CSV
           dados = carregarCSV();
       } catch (IOException e) {
           e.printStackTrace();
       }

       // Configura o gráfico de barras
       CategoryAxis xAxis = new CategoryAxis();
       NumberAxis yAxis = new NumberAxis();
       BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
       
       // Define o título do gráfico
       barChart.setTitle("Sobrevivência por Classe");
       // Define o rótulo do eixo X
       xAxis.setLabel("Classe dos Passageiros");
       // Define o rótulo do eixo Y
       yAxis.setLabel("Quantidade de Passageiros");

       XYChart.Series<String, Number> series = new XYChart.Series<>();
       series.setName("Sobreviveu");

       int[] classeSobreviventes = new int[3];

       // Processa os dados para o gráfico de classe
       for (String[] dado : dados) {
           if (dado[0].equals("1")) { // Verifica se o passageiro sobreviveu (1)
               if (dado[1].equals("1")) { //Verifica a qual classe pertence o passageiro
                   classeSobreviventes[0]++;
               } else if (dado[1].equals("2")) {
                   classeSobreviventes[1]++;
               } else {
                   classeSobreviventes[2]++;
               }
           }
       }

       // Adiciona os dados ao gráfico
       series.getData().add(new XYChart.Data<>("Classe 1", classeSobreviventes[0]));
       series.getData().add(new XYChart.Data<>("Classe 2", classeSobreviventes[1]));
       series.getData().add(new XYChart.Data<>("Classe 3", classeSobreviventes[2]));

       barChart.getData().add(series);

       // Cria e exibe a janela do gráfico
       Stage stage = new Stage();
       stage.setTitle("Sobrevivência por Classe");
       stage.setScene(new Scene(barChart, 600, 400));
       stage.show();
   }

    // Outros métodos (exibirGraficoIdade e exibirGraficoSexo) seguem uma lógica semelhante.

    @FXML
    void exibirGraficoIdade(ActionEvent event) throws IOException {
        try {
            dados = null;
            dados = carregarCSV();
        } catch (IOException e) {
            e.printStackTrace();
        }

        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        
        barChart.setTitle("Sobrevivência por Idade");
        xAxis.setLabel("Idade dos Passageiros");
        yAxis.setLabel("Quantidade de Passageiros");

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Sobreviveu");

        int[] gruposEtarios = new int[5]; // Faixas etárias: 0-20, 21-40, 41-60, 61-80, 81+
        
        for (String[] dado : dados) {
            if (dado[0].equals("1")) { // Verifica se o passageiro sobreviveu (1)
                if (Double.parseDouble(dado[4]) <= 20) { // Verifica qual a idade do passageiro           
                    gruposEtarios[0]++;
                } else if (Double.parseDouble(dado[4]) <= 40) {
                    gruposEtarios[1]++;
                } else if (Double.parseDouble(dado[4]) <= 60) {
                    gruposEtarios[2]++;
                } else if (Double.parseDouble(dado[4]) <= 80) {
                    gruposEtarios[3]++;
                } else {
                    gruposEtarios[4]++;
                }
            }
        }

        series.getData().add(new XYChart.Data<>("0-20", gruposEtarios[0]));
        series.getData().add(new XYChart.Data<>("21-40", gruposEtarios[1]));
        series.getData().add(new XYChart.Data<>("41-60", gruposEtarios[2]));
        series.getData().add(new XYChart.Data<>("61-80", gruposEtarios[3]));
        series.getData().add(new XYChart.Data<>("81+", gruposEtarios[4]));

        barChart.getData().add(series);

        Stage stage = new Stage();
        stage.setTitle("Sobrevivência por Idade");
        stage.setScene(new Scene(barChart, 600, 400));
        stage.show();
    }

    @FXML
    void exibirGraficoSexo(ActionEvent event) throws IOException {
        try {
            dados = null;
            dados = carregarCSV();
        } catch (IOException e) {
            e.printStackTrace();
        }


        PieChart pieChart = new PieChart();
        pieChart.setTitle("Sobrevivência por Sexo");

        int homens = 0;
        int mulheres = 0;

        for (String[] dado : dados) {
            if (dado[0].equals("1")) { // Verifica se o passageiro sobreviveu (1)
                if (dado[3].equals("male")) { // Verifica se o passageiro é homem ou mulher
                    homens++;
                } else {
                    mulheres++;
                }
            }
        }

        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
                    new PieChart.Data("Masculino", homens),
                    new PieChart.Data("Feminino", mulheres)
        );

        pieChart.setData(pieChartData);

        Stage stage = new Stage();
        stage.setTitle("Sobrevivência por Sexo");
        stage.setScene(new Scene(pieChart, 600, 400));
        stage.show();
    }

    public List<String[]> carregarCSV() throws IOException {
        List<String[]> linhas = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE_PATH))) {
            String linha;

            while ((linha = reader.readLine()) != null) {
                String[] divisor = linha.split(",");
                linhas.add(divisor);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (new BufferedReader(new FileReader(CSV_FILE_PATH)) != null) {
                try {
                    new BufferedReader(new FileReader(CSV_FILE_PATH)).close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        return linhas;
    }

}