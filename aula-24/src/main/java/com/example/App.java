package com.example;
import com.example.Item.*;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.data.category.DefaultCategoryDataset;

public class App {
    public static void main(String[] args) throws Exception {
        int[] tamanhos = { 10000, 20000, 30000, 40000, 50000, 60000, 70000, 80000, 90000, 100000 };

        // Aqui é declarado quatro conjunto de dados, que armazenaram os dados do gráfico
        DefaultCategoryDataset dadosOrdenado01 = new DefaultCategoryDataset();
        DefaultCategoryDataset dadosAleatorio01 = new DefaultCategoryDataset();
        DefaultCategoryDataset dadosOrdenado02 = new DefaultCategoryDataset();
        DefaultCategoryDataset dadosAleatorio02 = new DefaultCategoryDataset();
        
        /* 
            Neste loop, para cada tamanho especificado, são criadas árvores SBB ordenadas e aleatórias. 
            Depois é feita a pesquisa de um elemento não existente em cada árvore, e os resultados como tempo
            e número de comparações realizadas são adicionados aos conjuntos de dados.
        */
        for (int tamanho : tamanhos) {
            ArvoreSBB arvoreOrdenada = criarArvoreOrdenada(tamanho);
            ArvoreSBB arvoreAleatoria = criarArvoreAleatoria(tamanho);

            Item elementoNaoExistente = new Item(tamanho + 1);

            Long tempoOrdenada = medirTempoPesquisa(arvoreOrdenada, elementoNaoExistente);
            Long tempoAleatoria = medirTempoPesquisa(arvoreAleatoria, elementoNaoExistente);

            Integer tam = tamanho;

            dadosOrdenado01.setValue(arvoreOrdenada.getComparacoes(), tam, tam);
            dadosAleatorio01.setValue(arvoreAleatoria.getComparacoes(), tam, tam);
            dadosOrdenado02.setValue(tempoOrdenada, tam, tam);
            dadosAleatorio02.setValue(tempoAleatoria, tam, tam);

            System.out.println("Tamanho: " + tamanho);
            System.out.println("Árvore Ordenada - Comparações: " + arvoreOrdenada.getComparacoes());
            System.out.println("Árvore Ordenada - Tempo (ns): " + tempoOrdenada);
            System.out.println("Árvore Aleatória - Comparações: " + arvoreAleatoria.getComparacoes());
            System.out.println("Árvore Aleatória - Tempo (ns): " + tempoAleatoria);
            System.out.println();
        }
        
        // Neste loop, para cada tamanho especificado, são criadas árvores SBB ordenadas e aleatórias. 
        // É medido o tempo de pesquisa de um elemento não existente em cada árvore, e os resultados 
        // são adicionados aos conjuntos de dados.
        JFreeChart graficoOrdenado01 = ChartFactory.createBarChart("Análise de Árvores Ordenadas", 
        "Tamanho", "Qtd. de Comparações", dadosOrdenado01);
        JFreeChart graficoAleatorio01 = ChartFactory.createBarChart("Análise de Árvores Aleatórias", 
        "Tamanho", "Qtd. de Comparações", dadosAleatorio01);
        JFreeChart graficoOrdenado02 = ChartFactory.createBarChart("Análise de Árvores Ordenadas", 
        "Tamanho", "Tempo (ns)", dadosOrdenado02);
        JFreeChart graficoAleatorio02 = ChartFactory.createBarChart("Análise de Árvores Aleatórias", 
        "Tamanho", "Tempo (ns)", dadosAleatorio02);

        // Ajustar a largura das barras
        CategoryPlot plot01 = (CategoryPlot) graficoAleatorio01.getPlot();
        plot01.getDomainAxis().setCategoryMargin(0.0005); 
        CategoryPlot plot02 = (CategoryPlot) graficoOrdenado01.getPlot();
        plot02.getDomainAxis().setCategoryMargin(0.0005); 
        CategoryPlot plot03 = (CategoryPlot) graficoAleatorio02.getPlot();
        plot03.getDomainAxis().setCategoryMargin(0.0005); 
        CategoryPlot plot04 = (CategoryPlot) graficoOrdenado02.getPlot();
        plot04.getDomainAxis().setCategoryMargin(0.0005); 

        // Modificar as cores das barras
        Color[] cores = {Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.ORANGE, Color.MAGENTA, 
            Color.CYAN, Color.PINK, Color.LIGHT_GRAY, Color.DARK_GRAY};
        for (int i = 0; i < dadosAleatorio01.getRowCount(); i++) 
            plot01.getRenderer().setSeriesPaint(i, cores[i % cores.length]);
        for (int i = 0; i < dadosOrdenado01.getRowCount(); i++) 
            plot02.getRenderer().setSeriesPaint(i, cores[i % cores.length]);
        for (int i = 0; i < dadosAleatorio02.getRowCount(); i++) 
            plot03.getRenderer().setSeriesPaint(i, cores[i % cores.length]);
        for (int i = 0; i < dadosOrdenado02.getRowCount(); i++) 
            plot04.getRenderer().setSeriesPaint(i, cores[i % cores.length]);

        exibirGrafico("Árvores Ordenadas", graficoOrdenado01);
        exibirGrafico("Árvores Aleatórias", graficoAleatorio01);
        exibirGrafico("Árvores Ordenadas", graficoOrdenado02);
        exibirGrafico("Árvores Aleatórias", graficoAleatorio02);
    }

    /*
        O método criarArvoreOrdenada recebe um tamanho como parâmetro e retorna uma árvore SBB 
        ordenada com elementos de 1 até o tamanho. Ele insere os elementos na árvore em ordem crescente. 
    */
    private static ArvoreSBB criarArvoreOrdenada(int tamanho) {
        ArvoreSBB arvore = new ArvoreSBB();

        for (int i = 1; i <= tamanho; i++)
            arvore.insere(new Item(i));
        return arvore;
    }

    /*
        O método criarArvoreAleatoria recebe um tamanho como parâmetro e retorna 
        uma árvore SBB aleatória com elementos gerados aleatoriamente.  
    */
    private static ArvoreSBB criarArvoreAleatoria(int tamanho) {
        ArvoreSBB arvore = new ArvoreSBB();
        Random random = new Random();

        for (int i = 1; i <= tamanho; i++)
            arvore.insere(new Item(random.nextInt(tamanho * 10))); 
        return arvore;
    }

    /*
        O método medirTempoPesquisa recebe uma árvore SBB e um elemento como parâmetros, 
        mede o tempo necessário para pesquisar o elemento na árvore e retorna esse tempo 
        em nanossegundos.  
    */
    private static Long medirTempoPesquisa(ArvoreSBB arvore, Item elemento) {
        long inicio = System.nanoTime();
        arvore.pesquisa(elemento);
        long fim = System.nanoTime();

        return fim - inicio;
    }

    /*
        O método exibirGrafico recebe um título e um gráfico JFreeChart como parâmetros. 
        Ele cria uma janela Swing para exibir o gráfico, ajustando seu tamanho e adicionando 
        um ChartPanel que contém o gráfico. 
    */
    private static void exibirGrafico(String titulo, JFreeChart chart) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame(titulo);
            frame.setSize(800, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            ChartPanel chartPanel = new ChartPanel(chart);
            chartPanel.setPreferredSize(new Dimension(600, 400));
            frame.getContentPane().add(chartPanel, BorderLayout.CENTER);

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}