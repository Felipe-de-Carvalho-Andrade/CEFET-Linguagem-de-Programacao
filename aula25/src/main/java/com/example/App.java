package com.example;

import java.util.Random;

public class App<T extends Comparable<T>> {
    public static void main(String[] args) {
        // Gera valores aleatórios que são adicionados em um vetor do tipo Integer
        Random gerador = new Random();
        Integer[] randomArray = new Integer[1000];
        for (int i = 0; i < 1000; i++)
            randomArray[i] = gerador.nextInt(1000);

        // Teste do algoritmo de ordenação com o vetor do tipo Integer
        double tempoInicial = converterTempo(System.nanoTime());
        bubbleSort(randomArray);
        double tempoFinal = converterTempo(System.nanoTime());
        System.out.println("Tempo Bubble Sort (Integer): " + (tempoFinal - tempoInicial) + " segundos");

        // Gera valores aleatórios que são adicionados em um vetor dp tipo Double
        Double[] randomArrayDouble = new Double[1000];
        for (int i = 0; i < 1000; i++)
            randomArrayDouble[i] = gerador.nextDouble();

        // Teste do algoritmo de ordenação com o vetor do tipo Double
        tempoInicial = converterTempo(System.nanoTime());
        bubbleSort(randomArrayDouble);
        tempoFinal = converterTempo(System.nanoTime());
        System.out.println("Tempo Bubble Sort (Double): " + (tempoFinal - tempoInicial) + " segundos");

        // Gera valores aleatórios que são adicionados em um vetor do tipo Character
        Character[] randomArrayChar = new Character[1000];
        for (int i = 0; i < 1000; i++)
            randomArrayChar[i] = (char) ('a' + gerador.nextInt(26));

        // Teste do algoritmo de ordenação com o vetor do tipo Character
        tempoInicial = converterTempo(System.nanoTime());
        bubbleSort(randomArrayChar);
        tempoFinal = converterTempo(System.nanoTime());
        System.out.println("Tempo Bubble Sort (Character): " + (tempoFinal - tempoInicial) + " segundos");
    }

    // Implementação do Bubble Sort melhorado com Generics
    public static <T extends Comparable<T>> void bubbleSort(T[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j].compareTo(array[j + 1]) > 0) {
                    T temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    // Método que converte nanosegundos em segundos
    public static double converterTempo(long nano) {
        return nano / (Math.pow(10, 9));
    }
}