package com.example;

import javax.swing.JOptionPane;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        ArrayList<Agenda> contatos = new ArrayList<>();
        Agenda agendaController = new Agenda();

        // Contatos iniciais
        contatos.add(new Agenda("Gustavo A", "(70) 9 0000-0000", "gmail"));
        contatos.add(new Agenda("Gabriel S", "(70) 9 0000-1111", "outlook"));
        contatos.add(new Agenda("Fernanda", "(70) 9 1111-0000", "yahoo"));

        Criptografia criptografia = new Criptografia();

        int escolhaExercicio;
        do {
            escolhaExercicio = solicitarInteiro(
                    "Escolha o exercício:\n1 - Agenda\n2 - Criptografia\n3 - Sair");

            switch (escolhaExercicio) {
                case 1 -> menuAgenda(contatos, agendaController);
                case 2 -> menuCriptografia(criptografia);
                case 3 -> JOptionPane.showMessageDialog(null, "Programa encerrado. Até mais!");
                default -> JOptionPane.showMessageDialog(null, "Opção inválida! Tente novamente.");
            }

        } while (escolhaExercicio != 3);
    }

    // Menu da Agenda
    private static void menuAgenda(ArrayList<Agenda> contatos, Agenda agendaController) {
        int opcaoAgenda;
        do {
            opcaoAgenda = solicitarInteiro(
                    "Menu Agenda:\n" +
                    "1 - Adicionar contato\n" +
                    "2 - Remover contato\n" +
                    "3 - Atualizar contato\n" +
                    "4 - Consultar contato\n" +
                    "5 - Listar todos os contatos\n" +
                    "6 - Voltar ao menu principal");

            switch (opcaoAgenda) {
                case 1 -> agendaController.adiciona(contatos);
                case 2 -> agendaController.remove(contatos, solicitarTexto("Digite o nome do contato:"));
                case 3 -> agendaController.atualizarContato(contatos, solicitarTexto("Digite o nome do contato:"));
                case 4 -> agendaController.exibir(contatos, solicitarTexto("Digite o nome do contato:"));
                case 5 -> agendaController.exibirTudo(contatos);
                case 6 -> JOptionPane.showMessageDialog(null, "Voltando ao menu principal...");
                default -> JOptionPane.showMessageDialog(null, "Opção inválida! Tente novamente.");
            }
        } while (opcaoAgenda != 6);
    }

    // Menu da Criptografia
    private static void menuCriptografia(Criptografia criptografia) {
        int opcaoCriptografia;
        do {
            opcaoCriptografia = solicitarInteiro(
                    "Menu Criptografia:\n" +
                    "1 - Cifra de César\n" +
                    "2 - Cifra numérica\n" +
                    "3 - Voltar ao menu principal");

            switch (opcaoCriptografia) {
                case 1 -> {
                    int chave = solicitarInteiro("Digite a chave:");
                    String mensagem = solicitarTexto("Digite a mensagem a ser criptografada:");
                    String cript = criptografia.criptografar(chave, mensagem);
                    String descript = criptografia.descriptografar(chave, cript);
                    JOptionPane.showMessageDialog(null,
                            "Mensagem Criptografada: " + cript +
                            "\nMensagem Descriptografada: " + descript);
                }
                case 2 -> {
                    int chave = solicitarInteiro("Digite a chave:");
                    String mensagem = solicitarTexto("Digite a mensagem a ser criptografada:");
                    String cript = criptografia.criptografar02(chave, mensagem);
                    String descript = criptografia.descriptografar02(chave, cript);
                    JOptionPane.showMessageDialog(null,
                            "Mensagem Criptografada: " + cript +
                            "\nMensagem Descriptografada: " + descript);
                }
                case 3 -> JOptionPane.showMessageDialog(null, "Voltando ao menu principal...");
                default -> JOptionPane.showMessageDialog(null, "Opção inválida! Tente novamente.");
            }

        } while (opcaoCriptografia != 3);
    }

    public static int solicitarInteiro(String mensagem) {
        return Integer.parseInt(JOptionPane.showInputDialog(mensagem));
    }
     
    public static String solicitarTexto(String mensagem) {
        return JOptionPane.showInputDialog(mensagem);
    }
}