package com.example;

import java.util.Calendar;
import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) {
        // Criação do cartão com o nome real do titular
        cartaoCredito cartao = new cartaoCredito(
                "111.111.111-11", "4", "00121",
                "23456", "9", "Ana", 123, 1525.00,
                Calendar.getInstance(), null);

        // Preparando a data de validade
        Calendar validade = Calendar.getInstance();

        // Exibindo todos os dados do cartão na tela
        String infoCartao = "=== DADOS DO CARTÃO ===\n" +
                "CPF do titular: " + cartao.getCpf() + "\n" +
                "Número da bandeira: " + cartao.getNumeroBandeira() + "\n" +
                "Número do banco: " + cartao.getNumeroBanco() + "\n" +
                "Número da conta: " + cartao.getNumeroContaCliente() + "\n" +
                "Dígito verificador: " + cartao.getDigitoVerificador() + "\n" +
                "Nome do titular: " + cartao.getNomeCliente() + "\n" +
                "Código de segurança (CVV): " + cartao.getCodigoSeguranca() + "\n" +
                "Limite do cartão: R$ " + cartao.getLimite() + "\n\n" +
                "=== INFORMAÇÕES FORMATADAS ===\n" +
                "Número do cartão: " + cartao.numeroFormatoCartao(
                        cartao.getNumeroBandeira(),
                        cartao.getNumeroBanco(),
                        cartao.getNumeroContaCliente(),
                        cartao.getDigitoVerificador()) + "\n" +
                "Data de vencimento: " + cartao.dataVencimentoCartao(validade) + "\n" +
                "Nome no cartão: " + cartao.nomeFormatoCartao(cartao.getNomeCliente());

        // Mostrando na tela
        JOptionPane.showMessageDialog(null, infoCartao);

        double valorCompra01 = Double.parseDouble(JOptionPane.showInputDialog(
                "Qual o valor da sua compra à vista?"));
        cartao.compraCredito(valorCompra01);

        double valorCompra02 = Double.parseDouble(JOptionPane.showInputDialog(
                "Qual o valor da sua compra parcelada?"));
        int qtdParcelas = Integer.parseInt(JOptionPane.showInputDialog(
                "Em quantas parcelas deseja dividir?"));
        cartao.compraCredito(valorCompra02, qtdParcelas);

        double pagamento = Double.parseDouble(JOptionPane.showInputDialog(
                "Qual o valor do pagamento que deseja realizar?"));
        cartao.Pagamento(pagamento);

        cartao.mostraFaturas();

        // Compra parcelada com juros
        cartao.compraParceladaJuros(1200.00, 12);

    }
}