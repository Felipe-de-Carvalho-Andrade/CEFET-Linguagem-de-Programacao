package com.example;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<PoupancaBanco> clientes = new ArrayList<>();
        PoupancaBanco poupancaBanco = new PoupancaBanco(null, null, null, 0, null, null);
        int qtdClientes = Integer.parseInt(JOptionPane.showInputDialog("Quantos clientes deseja adicionar?"));

        for (int i = 1; i <= qtdClientes; i++) {
            String nome = JOptionPane.showInputDialog("Nome do cliente " + i + ": ");
            String cpf = JOptionPane.showInputDialog("CPF do cliente " + i + ": ");
            String banco = JOptionPane.showInputDialog("Nº do Banco do cliente " + i + ": ");
            String conta = JOptionPane.showInputDialog("Nº da Conta do cliente " + i + ": ");
            String agencia = JOptionPane.showInputDialog("Nº da Agência do cliente " + i + ": ");
            double saldo = Float.parseFloat(JOptionPane.showInputDialog("Saldo do cliente " + i + ": "));

            clientes.add(new PoupancaBanco(banco, conta, agencia, saldo, cpf, nome));
        }

        int opcao;
        do {
            opcao = Integer.parseInt(JOptionPane.showInputDialog("O que desejas fazer?\n1 - Depositar\n2 - Sacar\n3 - Transferir\n" + 
            "4 - Sair"));
            switch (opcao) {
                case 01:
                        String numeroConta = JOptionPane.showInputDialog("Número da Conta onde irá depositar: ");
                        String numeroBanco = JOptionPane.showInputDialog("Número do Banco onde irá depositar: ");
                        String numeroAgencia = JOptionPane.showInputDialog("Número da Agência onde irá depositar: ");
                        String cpf = JOptionPane.showInputDialog("Digite seu CPF: ");
                        double deposito = Float.parseFloat(JOptionPane.showInputDialog("Valor do depóstio: "));
    
                        poupancaBanco.deposito(deposito, numeroConta, numeroBanco, numeroAgencia, cpf, clientes);
                    break;
                case 02: 
                    String numeroConta02 = JOptionPane.showInputDialog("Número da Conta onde irá sacar: ");
                    String numeroBanco02 = JOptionPane.showInputDialog("Número do Banco onde irá sacar: ");
                    String numeroAgencia02 = JOptionPane.showInputDialog("Número da Agência onde irá sacar: ");
                    String cpf02 = JOptionPane.showInputDialog("Digite seu CPF: ");
                    double saque = Float.parseFloat(JOptionPane.showInputDialog("Valor do saque: "));

                    poupancaBanco.saque(saque, numeroConta02, numeroBanco02, numeroAgencia02, cpf02, clientes);
                    break;
                case 03: 
                    PoupancaBanco contaDestino = new PoupancaBanco("12", "3456", 
                    "789", 1000.00, "12345678", "Paulo Gedes");
                    String numeroConta03 = JOptionPane.showInputDialog("Número da Conta de onde irá transferir: ");
                    String numeroBanco03 = JOptionPane.showInputDialog("Número do Banco de onde irá transferir: ");
                    String numeroAgencia03 = JOptionPane.showInputDialog("Número da Agência de onde irá transferir: ");
                    String cpf03 = JOptionPane.showInputDialog("Digite seu CPF: ");
                    double valorTransferencia = Float.parseFloat(JOptionPane.showInputDialog("Valor da transferência: "));

                    clientes.add(contaDestino);

                    poupancaBanco.transferir(contaDestino, valorTransferencia, numeroConta03, numeroBanco03, numeroAgencia03, cpf03, clientes);
                    break;
                default:
                    break;
            }
        } while (opcao != 4);      
        
    }
}
