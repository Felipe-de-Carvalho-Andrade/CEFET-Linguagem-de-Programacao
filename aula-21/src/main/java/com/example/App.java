package com.example;

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        try (Scanner reader = new Scanner(System.in)) {
            //Parte 1 - Verificação de Expressão
            System.out.printf("Digite uma expressao: ");

            String expressao = reader.nextLine();

            if (verificaParenteses(expressao)) {
                System.out.println("A expressão possui a quantidade correta de parênteses.\n");
            } else {
                System.out.println("A expressão possui parênteses desbalanceados.\n");
            }

            //Parte 2 - Mover Elementos
            Pilha pilha01 = new Pilha();
            Pilha pilha02 = new Pilha();
            Pilha pilha03 = new Pilha();

            pilha01.push(1);
            pilha02.push(2);
            pilha03.push(3);

            int movimento;

            do {
                System.out.println("Configuração atual:");
                System.out.println("Pilha 1: " + pilha01.top());
                System.out.println("Pilha 2: " + pilha02.top());
                System.out.println("Pilha 3: " + pilha03.top());

                System.out.printf("\nDigite a pilha de origem (1, 2, 3) ou -1 para sair: ");
                movimento = reader.nextInt();
                System.out.printf("Digite a pilha de destino (1, 2, 3): ");
                int destino = reader.nextInt();

                if (movimento == -1) {
                    break;
                } else if (movimento < 1 || movimento > 3 || destino < 1 || destino > 3) {
                    System.out.println("Pilha inválida. Digite 1, 2 ou 3.");
                    continue;
                }

                if (movimentaElementos(pilha01, pilha02, pilha03, movimento, destino)) {
                    System.out.println("Movimento realizado com sucesso.");
                } else {
                    System.out.println("Não foi possível realizar o movimento. A pilha de origem está vazia.");
                }

                System.out.println();

            } while (movimento != -1);
        }
        
    }

    public static boolean verificaParenteses(String expressao) {
        Pilha pilha = new Pilha();
        
        for (int i = 0; i < expressao.length(); i++) {
          if ((expressao.charAt(i)) == '(') {
            pilha.push(expressao.charAt(i));
          } else if ((expressao.charAt(i)) == ')') {
            Object topo = pilha.pop();
            if (topo == null) {
                return false;
            }
          }  
        }

        if (pilha.pop() != null) {
            return false;
        }
        
        return true;
    }

    public static boolean movimentaElementos(Pilha pilha01, Pilha pilha02, Pilha pilha03, int origem, int destino) {
        Object elemento;

        switch (origem) {
            case 1:
                elemento = pilha01.pop();
                break;
            case 2:
                elemento = pilha02.pop();
                break;
            case 3:
                elemento = pilha03.pop();
                break;        
            default:
                return false;
        }

        switch (destino) {
            case 1:
                pilha01.push(elemento);
                return true;
            case 2:
                pilha02.push(elemento);
                return true;
            case 3:
                pilha03.push(elemento);
                return true;        
            default:
                return false;
        }
    }
}