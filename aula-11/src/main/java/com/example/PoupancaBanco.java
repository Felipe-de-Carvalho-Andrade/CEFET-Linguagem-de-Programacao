package com.example;

import java.util.*;
import javax.swing.JOptionPane;

public class PoupancaBanco {
    private String numeroBanco;
    private String numeroConta;
    private String nummeroAgencia;
    private double saldo;
    private String cpf;
    private String nome;

    public String getNumeroBanco() {
        return numeroBanco;
    }
    public void setNumeroBanco(String numeroBanco) {
        this.numeroBanco = numeroBanco;
    }
    public String getNumeroConta() {
        return numeroConta;
    }
    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }
    public String getNummeroAgencia() {
        return nummeroAgencia;
    }
    public void setNummeroAgencia(String nummeroAgencia) {
        this.nummeroAgencia = nummeroAgencia;
    }
    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public PoupancaBanco(String numeroBanco, String numeroConta, String nummeroAgencia, double saldo, String cpf,
        String nome) {
        this.numeroBanco = numeroBanco;
        this.numeroConta = numeroConta;
        this.nummeroAgencia = nummeroAgencia;
        this.saldo = saldo;
        this.cpf = cpf;
        this.nome = nome;
    }

    public void deposito(double valorDeposito, String conta, String banco, String agencia, String cpf,
        ArrayList<PoupancaBanco> clientes) throws NegativeNumberException {
        try {
            if (valorDeposito < 0)
                throw new NegativeNumberException("Número negativos não são permitidos");
            else if (verificaConta(conta, banco, agencia, cpf, clientes) == false)
                System.out.println("Conta inexistente!");
            else
                for (PoupancaBanco cliente : clientes) {
                    if (cpf.equals(cliente.cpf)) {
                        cliente.saldo += valorDeposito;
                        JOptionPane.showMessageDialog(null, "Novo saldo: " + cliente.saldo + "\n");
                    }
                }
        } catch (NegativeNumberException e) {
            System.err.printf("%n%s%n", e);
        }
    }

    public void saque(double valorSaque, String conta, String banco, String agencia, String cpf,
        ArrayList<PoupancaBanco> clientes) throws NegativeNumberException, IllegalArgumentException {
        try {
            if (valorSaque < 0)
                throw new NegativeNumberException("Número negativos não são permitidos");
            else if (valorSaque > 1000.00)
                throw new IllegalArgumentException("O valor do saque deve estar entre R$1,00 e R$1.000,00!");
            else if (verificaConta(conta, banco, agencia, cpf, clientes) == false)
                System.out.println("Conta inexistente!");
            else
                for (PoupancaBanco cliente : clientes) {
                    if (cpf.equals(cliente.cpf)) {
                        if (valorSaque > cliente.saldo) {
                            JOptionPane.showMessageDialog(null, "Saldo insuficiente para realizar o saque!");                            
                            break;
                        } else {
                            cliente.saldo -= valorSaque;
                            JOptionPane.showMessageDialog(null, "Novo saldo: " + cliente.saldo + "\n");
                        }
                    }
                }
        } catch (NegativeNumberException e) {
            System.err.printf("%n%s%n", e);
        }
    }

    public void transferir(PoupancaBanco contaDestino, double valorTransferencia, String conta, String banco, 
    String agencia, String cpf, ArrayList<PoupancaBanco> clientes) throws NegativeNumberException {
        try {
            if (valorTransferencia < 0) 
                throw new NegativeNumberException("Número negativos não são permitidos");
            else if (verificaConta(conta, banco, agencia, cpf, clientes) == false)
                System.out.println("Conta de origem inexistente!");
            else if (verificaConta(contaDestino.numeroConta, contaDestino.numeroBanco, 
                contaDestino.nummeroAgencia, contaDestino.cpf, clientes) == false) 
                System.out.println("Conta de destino inexistente!");
            else 
                for (PoupancaBanco cliente : clientes) {
                    if (cpf.equals(cliente.cpf)) {
                        if (valorTransferencia > cliente.saldo) {
                            JOptionPane.showMessageDialog(null, "Saldo insuficiente para realizar a tranferência!");                            
                            break;
                        } else {
                            cliente.saldo -= valorTransferencia;
                            contaDestino.saldo += valorTransferencia;
                            JOptionPane.showMessageDialog(null, "TRANSFERÊNCIA REALIZADA COM SUCESSO!\nValor: " 
                            + valorTransferencia + "\nNovo saldo (Conta de Origem): " + cliente.saldo + "\nNovo saldo (Conta de Destino): " 
                            + contaDestino.saldo);
                        }
                    }
                }
        } catch (NegativeNumberException e) {
            System.err.printf("%n%s%n", e);
        }
    }

    public boolean verificaConta(String conta, String banco, String agencia, String cpf,
            ArrayList<PoupancaBanco> clientes) {
        for (PoupancaBanco cliente : clientes)
            if (conta.equals(cliente.numeroConta) && banco.equals(cliente.numeroBanco)
                    && agencia.equals(cliente.nummeroAgencia) &&
                    cpf.equals(cliente.cpf))
                return true;

        return false;
    }
}