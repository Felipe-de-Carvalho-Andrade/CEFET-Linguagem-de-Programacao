package com.example;

import java.util.Arrays;
import java.util.Random;

public class App {
    public static void main(String[] args) {
        int[] smallArray = {5, 2, 9, 1, 5, 6};
        int[] orderedArray = new int[100000];
        int[] reverseArray = new int[100000];
        int[] randomArray = new int[100000];

        Random gerador = new Random();
        double tempoInicial;
        double tempoFinal;

        // Preenchimento dos vetores em ordem crescente, decrescente e em ordem aleatória
        for (int i = 0; i < 100000; i++) 
            orderedArray[i] = i;
        for (int i = 0; i < 100000; i++) 
            reverseArray[i] = 100000 - i;
        for (int i = 0; i < 100000; i++) 
            randomArray[i] = gerador.nextInt(100000);

        // Testando com vetores pequenos
        int[] smallArrayBubble = Arrays.copyOf(smallArray, smallArray.length);
        bubbleSort(smallArrayBubble);
        System.out.println("Bubble Sort: " + Arrays.toString(smallArrayBubble));
        
        int[] smallArraySelection = Arrays.copyOf(smallArray, smallArray.length);
        selectionSort(smallArraySelection);
        System.out.println("Seleção Sort: " + Arrays.toString(smallArraySelection));
        
        int[] smallArrayInsertion = Arrays.copyOf(smallArray, smallArray.length);
        insertionSort(smallArrayInsertion);
        System.out.println("Inserção Sort: " + Arrays.toString(smallArrayInsertion));

        int[] smallArrayShell = Arrays.copyOf(smallArray, smallArray.length);
        shellSort(smallArrayShell);
        System.out.println("Shell Sort: " + Arrays.toString(smallArrayShell));

        System.out.println("\nVetores Ordenados");
        // Testando com vetores ordenados
        int[] orderedArrayBubble = Arrays.copyOf(orderedArray, orderedArray.length);
        tempoInicial = converterTempo(System.nanoTime());
        bubbleSort(orderedArrayBubble);
        tempoFinal = converterTempo(System.nanoTime());
        System.out.println("Tempo Bubble Sort: " + (tempoFinal - tempoInicial) + " segundos");

        int[] orderedArraySelection = Arrays.copyOf(orderedArray, orderedArray.length);
        tempoInicial = converterTempo(System.nanoTime());
        selectionSort(orderedArraySelection);
        tempoFinal = converterTempo(System.nanoTime());
        System.out.println("Tempo Seleção Sort: " + (tempoFinal - tempoInicial) + " segundos");

        int[] orderedArrayInsertion = Arrays.copyOf(orderedArray, orderedArray.length);
        tempoInicial = converterTempo(System.nanoTime());
        insertionSort(orderedArrayInsertion);
        tempoFinal = converterTempo(System.nanoTime());
        System.out.println("Tempo Inserção Sort: " + (tempoFinal - tempoInicial) + " segundos");

        int[] orderedArrayShell = Arrays.copyOf(orderedArray, orderedArray.length);
        tempoInicial = converterTempo(System.nanoTime());
        shellSort(orderedArrayShell);
        tempoFinal = converterTempo(System.nanoTime());
        System.out.println("Tempo Shell Sort: " + (tempoFinal - tempoInicial) + " segundos");

        System.out.println("\nVetores Ordenados de Forma Inversa");
        // Testando com vetores na ordem inversa
        int[] reverseArrayBubble = Arrays.copyOf(reverseArray, reverseArray.length);
        tempoInicial = converterTempo(System.nanoTime());
        bubbleSort(reverseArrayBubble);
        tempoFinal = converterTempo(System.nanoTime());
        System.out.println("Tempo Bubble Sort: " + (tempoFinal - tempoInicial) + " segundos");

        int[] reverseArraySelection = Arrays.copyOf(reverseArray, reverseArray.length);
        tempoInicial = converterTempo(System.nanoTime());
        selectionSort(reverseArraySelection);
        tempoFinal = converterTempo(System.nanoTime());
        System.out.println("Tempo Seleção Sort: " + (tempoFinal - tempoInicial) + " segundos");

        int[] reverseArrayInsertion = Arrays.copyOf(reverseArray, reverseArray.length);
        tempoInicial = converterTempo(System.nanoTime());
        insertionSort(reverseArrayInsertion);
        tempoFinal = converterTempo(System.nanoTime());
        System.out.println("Tempo Inserção Sort: " + (tempoFinal - tempoInicial) + " segundos");

        int[] reverseArrayShell = Arrays.copyOf(reverseArray, reverseArray.length);
        tempoInicial = converterTempo(System.nanoTime());
        shellSort(reverseArrayShell);
        tempoFinal = converterTempo(System.nanoTime());
        System.out.println("Tempo Shell Sort: " + (tempoFinal - tempoInicial) + " segundos");

        System.out.println("\nVetores Aleatórios");
        // Testando com vetores aleatórios
        int[] randomArrayBubble = Arrays.copyOf(randomArray, randomArray.length);
        tempoInicial = converterTempo(System.nanoTime());
        bubbleSort(randomArrayBubble);
        tempoFinal = converterTempo(System.nanoTime());
        System.out.println("Tempo Bubble Sort: " + (tempoFinal - tempoInicial) + " segundos");

        int[] randomArraySelection = Arrays.copyOf(randomArray, randomArray.length);
        tempoInicial = converterTempo(System.nanoTime());
        selectionSort(randomArraySelection);
        tempoFinal = converterTempo(System.nanoTime());
        System.out.println("Tempo Seleção Sort: " + (tempoFinal - tempoInicial) + " segundos");

        int[] randomArrayInsertion = Arrays.copyOf(randomArray, randomArray.length);
        tempoInicial = converterTempo(System.nanoTime());
        insertionSort(randomArrayInsertion);
        tempoFinal = converterTempo(System.nanoTime());
        System.out.println("Tempo Inserção Sort: " + (tempoFinal - tempoInicial) + " segundos");

        int[] randomArrayShell = Arrays.copyOf(randomArray, randomArray.length);
        tempoInicial = converterTempo(System.nanoTime());
        shellSort(randomArrayShell);
        tempoFinal = converterTempo(System.nanoTime());
        System.out.println("Tempo Shell Sort: " + (tempoFinal - tempoInicial) + " segundos");
    }

    // Implementação do Shell Sort
    public static void shellSort(int[] array) {
        int h = 1, j, c;

        while (h < array.length) 
            h = h * 3 + 1;
        h = h / 3;
        
        while (h > 0) {
            for (int i = h; i < array.length; i++) {
                c = array[i];
                j = i;

                while (j >= h && array[j - h] > c) {
                    array[j] = array[j - h];
                    j = j - h;
                }
                array[j] = c;
            }
            h = h / 2;
        }
    }

    // Implementação do Bubble Sort melhorado
    public static void bubbleSort(int[] array) {
        int aux;
        for (int i = 0; i < (array.length - i); i++) {
            for (int j = 0; j < ((array.length - 1) - i); j++) {
                if (array[j+1] < array[j]) {
                    aux = array[j];
                    array[j] = array[j+1];
                    array[j+1] = aux;
                }
            }
        }
    }
    
    // Implementação do Selection Sort
    public static void selectionSort(int[] array) {
        int aux, menor;
        for (int i = 0; i < array.length - 1; i++) {
            menor = i;
            for (int j = i + 1; j < array.length; j++) 
                if (array[j] < array[menor])    
                    menor = j;
            if (array[i] != array[menor]) {
                aux = array[i];
                array[i] = array[menor];
                array[menor] = aux;
            }
        }
    }

    // Implementação do Insertion Sort
    public static void insertionSort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int chave = array[i], j = i - 1;

            while (j >= 0 && array[j] > chave) {
                array[j + 1] = array[j];
                j = j - 1;
            }
            array[j + 1] = chave;
        }
    }

    // Método que converte nanosegundos em segundos
    public static double converterTempo(long nano) {
        return nano / (Math.pow(10, 9));
    }
}