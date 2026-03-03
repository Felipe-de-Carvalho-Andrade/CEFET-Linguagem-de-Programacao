package com.example;

import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) throws Exception {
        int escolha = Integer.parseInt(JOptionPane.showInputDialog("Qual programa deseja executar:\n\n" +
        "1 - Lista de Tarefas\n2 - Atendimento de Clientes\n"));

        switch (escolha) {
            case 1:
                listaTarefas();
                break;
            case 2:
                atenderClientes();
                break;
            default:
                JOptionPane.showMessageDialog(null,"Escolha Inválida!", "Aviso", JOptionPane.ERROR_MESSAGE);
                break;
        }
    }

    //Problema 1
    public static void listaTarefas() {
        ListaLigada listaTarefas = new ListaLigada();

        while (true) {
            int opcao = exibirMenu();

            switch (opcao) {
                case 1:
                    listaTarefas.addInicio(JOptionPane.showInputDialog("Digite a nova tarefa urgente: "));
                    break;
                case 2:
                    listaTarefas.addMeio(JOptionPane.showInputDialog("Digite a nova tarefa moderada: "),
                    Integer.parseInt(JOptionPane.showInputDialog("Digite o índice de inserção (começando de zero): ")));
                    break;
                case 3:
                    listaTarefas.addFinal(JOptionPane.showInputDialog("Digite a nova tarefa com pouca urgência: "));
                    break;
                case 4:
                    listaTarefas.Remover(JOptionPane.showInputDialog("Digite a tarefa que foi concluída: "));
                    break;
                case 5:
                    listaTarefas.listarTarefas();
                    break;
                case 6:
                    listaTarefas.imprimirTarefasPendentes();
                    break;
                case 7:
                    JOptionPane.showMessageDialog(null, "Saindo do programa...");
                    System.exit(0);
                    break;
                default:
                    JOptionPane.showMessageDialog(null,"Opção Inválida!", "Aviso", JOptionPane.ERROR_MESSAGE);
                    break;
            }
        }
    }

    public static int exibirMenu() {
        String menu = "Selecione uma opção:\n\n" +
                "1 - Cadastrar nova tarefa urgente\n" +
                "2 - Cadastrar nova tarefa com urgência moderada\n" +
                "3 - Cadastrar nova tarefa com pouca urgência\n" +
                "4 - Remover tarefa concluída\n" +
                "5 - Listar tarefas\n" +
                "6 - Imprimir tarefas pendentes\n" +
                "7 - Sair\n";

        return Integer.parseInt(JOptionPane.showInputDialog(menu));
    }


    //Problema 2
    public static void atenderClientes() {
        Atendimento estabelecimento = new Atendimento();
        String menu = "Selecione uma opção:\n\n" +
                "1 - Adicionar Cliente\n" + 
                "2 - Atender Cliente\n" +
                "3 - Fechar Estabelecimento\n";

        while (true) {
            int opcao = Integer.parseInt(JOptionPane.showInputDialog(menu));
    
            switch (opcao) {
                case 1:
                    Cliente cliente = new Cliente(JOptionPane.showInputDialog("Qual o nome do cliente?"));
                    int resultado = JOptionPane.showConfirmDialog(null, "Seu atendimento é prioritário?");
                    estabelecimento.adicionarCliente(cliente, isPriority(resultado));
                    break;
                case 2:
                    estabelecimento.realizarAtendimento();
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Fechando estabelecimento...");
                    System.exit(0);
                    break;
    
                default:
                    JOptionPane.showMessageDialog(null, "Opção Inválida!", "Aviso", JOptionPane.ERROR_MESSAGE);
                    break;
            }
        }
    }
    
    public static boolean isPriority (int prioridade) {
        if (prioridade == JOptionPane.NO_OPTION)
            return false;
        else
            return true;
    }
}
