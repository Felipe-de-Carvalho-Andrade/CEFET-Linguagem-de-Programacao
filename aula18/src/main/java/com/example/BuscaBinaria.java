package com.example;

import java.util.Scanner;

public class BuscaBinaria {

    // Implementação da Busca Binária
    public static int buscaBinaria(int[] vetor, int elemento) {
        int comparacoes = 0;

        for (int inicio = 0, fim = vetor.length - 1; inicio <= fim; comparacoes++) {
            int meio = (inicio + fim) / 2;

            if (vetor[meio] == elemento) {
                System.out.println("Número de comparações: " + comparacoes);
                return meio;
            } 
            else if (vetor[meio] < elemento) {
                inicio = meio + 1;
            } 
            else {
                fim = meio - 1;
            }
        }

        System.out.println("Número de comparações: " + comparacoes);
        return 1; // Indica que o elemento não foi encontrado
    }

    public static void main(String[] args) {
        int[] vetor = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19}; // Vetor já ordenado

        System.out.println("Qual o elemento desejas encontrar?");

        Scanner reader = new Scanner(System.in);
        int elemento = reader.nextInt();

        int resultado = buscaBinaria(vetor, elemento);

        if (resultado != 1) {
            System.out.println("O elemento " + elemento + " foi encontrado na posição " + resultado);
        } else {
            System.out.println("O elemento " + elemento + " não foi encontrado no vetor.");
        }
    }
}