package com.example;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.StandardBarPainter;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.ui.RefineryUtilities;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class Controller implements Initializable {

    @FXML
    private Button btnCalcular;

    @FXML
    private TextField campoAno;

    @FXML
    private ComboBox<String> listaPaises;

    private ObservableList<String> obspaises;
    private List<Pais> paises = new ArrayList<>();

    @FXML
    void calcular(ActionEvent event) {
        String pais = listaPaises.getValue(); // Obtém o país selecionado pelo usuário
        String ano = campoAno.getText(); // Obtém o ano informado pelo usuário.

        // Verifica se ano e pais não estão vazio, e se o gráfico que será realizado será de pizza ou de barras
        if (pais != null && ano != null && !ano.isEmpty()) {
            if (pais.equals("Todos")) 
                criarGraficoPizza(ano); // Chama o método para criar um gráfico de pizza.
            else 
                criarGrafico(pais, ano); // Chama o método para criar um gráfico de barras.
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Método carrega a lista de países, ao se inicializar a aplicação.
        carregarPaises();
    }

    public void carregarPaises() {
        // Cria objetos do tipo Pais para representar os países da América do Sul.
        paises.add(new Pais("Argentina", 45195774.0, 1.009));
        paises.add(new Pais("Bolívia", 11673021.0, 1.012));
        paises.add(new Pais("Brasil", 220886771.0, 1.005));
        paises.add(new Pais("Chile", 19116201.0, 1.01));
        paises.add(new Pais("Colômbia", 50882891.0, 1.011));
        paises.add(new Pais("Equador", 17643054.0, 1.012));
        paises.add(new Pais("Guiana", 786552.0, 1.09));
        paises.add(new Pais("Guiana Francesa", 325828.0, 1.035));
        paises.add(new Pais("Paraguai", 7132538.0, 1.013));
        paises.add(new Pais("Peru", 33050325.0, 1.012));
        paises.add(new Pais("Suriname", 588552.0, 1.01));
        paises.add(new Pais("Uruguai", 3473730.0, 0.999));
        paises.add(new Pais("Venezuela", 28435940.0, 0.99));

        // Adiciona o nome dos paises ao ArrayList nomePais, que será usado para preencher a ComboBox.
        List<String> nomePais = new ArrayList<>();
        for (Pais pais : paises) 
            nomePais.add(pais.getNome());
        nomePais.add("Todos");

        // Cria uma lista observável com os nomes dos países.
        obspaises = FXCollections.observableArrayList(nomePais);
        listaPaises.setItems(obspaises);
    }

    public void criarGrafico(String pais, String ano) {
        // Cria um gráfico de barras.
        DefaultCategoryDataset dados = new DefaultCategoryDataset();
        Integer anoAtual = 2023;
        Pais paisEscolhido = obterNomeEscolhido(pais);

        // Este loop calcula e registra o crescimento populacional de um país específico ao longo dos anos,
        // a partir de 2023 até o ano especificado pelo usuário.
        for (int i = 0; i <= (Integer.parseInt(ano) - 2023); i++, anoAtual++) {
            // Define o valor da população atual do país para o ano atual no conjunto de dados.
            dados.setValue(paisEscolhido.getPopulacaoAtual(), "População", anoAtual);
            
            // Atualiza a população atual do país para o próximo ano, multiplicando-a pela taxa de crescimento do país.
            paisEscolhido.setPopulacaoAtual(paisEscolhido.getPopulacaoAtual() * paisEscolhido.getTaxaCrescimento());
        }

        JFreeChart jChart = criarGraficoBarras("Crescimento Vegetativo " + pais, "Ano", "População", dados);
        exibirGrafico(jChart);
    }

    public void criarGraficoPizza(String ano) {
        // Calcula o crescimento populacional de cada país até o ano especificado pelo usuário.
        for (Pais pais : paises) {
            double populacao = pais.getPopulacaoAtual();

            for (int i = 0; i < (Integer.parseInt(ano) - 2023); i++)
                populacao *= pais.getTaxaCrescimento();
            
            pais.setPopulacaoAtual(populacao);
        }
        
        // Cria um gráfico de pizza com a distribuição da população dos países da América do Sul no ano especificado.
        DefaultPieDataset dataset = new DefaultPieDataset();
        
        for (Pais pais : paises) 
            dataset.setValue(pais.getNome(), pais.getPopulacaoAtual());
    
        JFreeChart jChart = criarGraficoPizza("População América do Sul em " + ano, dataset);
        exibirGrafico(jChart);
    }    

    private JFreeChart criarGraficoBarras(String title, String categoryAxisLabel, String valueAxisLabel,
            DefaultCategoryDataset dataset) {
        // Cria um gráfico de barras usando JFreeChart.
        JFreeChart jChart = ChartFactory.createBarChart(title, categoryAxisLabel, valueAxisLabel, dataset,
            PlotOrientation.VERTICAL, false, true, false);

        CategoryPlot plot = (CategoryPlot) jChart.getPlot();
        BarRenderer renderer = (BarRenderer) plot.getRenderer();

        // Configuração da estética do gráfico de barras.
        renderer.setSeriesPaint(0, java.awt.Color.BLUE);
        renderer.setMaximumBarWidth(0.05);
        renderer.setBarPainter(new StandardBarPainter());

        return jChart;
    }

    private JFreeChart criarGraficoPizza(String title, DefaultPieDataset dataset) {
        // Cria um gráfico de pizza usando JFreeChart.
        JFreeChart jChart = ChartFactory.createPieChart(title, dataset, true, true, true);

        PiePlot plot = (PiePlot) jChart.getPlot();
        plot.setBackgroundPaint(java.awt.Color.WHITE);

        return jChart;
    }

    private void exibirGrafico(JFreeChart chart) {
        // Exibe o gráfico em uma janela.
        ChartFrame chartFrame = new ChartFrame(chart.getTitle().getText(), chart, true);
        chartFrame.pack();

        RefineryUtilities.centerFrameOnScreen(chartFrame);
        chartFrame.setVisible(true);
    }

    private Pais obterNomeEscolhido(String nome) {
        // Encontra um objeto Pais com base no nome do país escolhido na lista suspensa.
        for (Pais pais : paises) 
            if (pais.getNome().equals(nome)) 
                return pais;

        return null;
    }
}
