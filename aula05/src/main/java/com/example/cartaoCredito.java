package com.example;

import java.util.Calendar;
import javax.swing.JOptionPane;
import java.text.DecimalFormat;

public class cartaoCredito {
    private String cpf;
    private String numeroBandeira;
    private String numeroBanco;
    private String numeroContaCliente;
    private String digitoVerificador;
    private String nomeCliente;
    private int codigoSeguranca;
    private Double limite;
    private double faturas[] = new double[12];
    private Calendar dataCriacao;
    private Calendar dataValidade;

    private DecimalFormat df = new DecimalFormat("#0.00");

    public cartaoCredito(String cpf, String numeroBandeira, String numeroBanco, String numeroContaCliente,
                         String digitoVerificador, String nomeCliente, int codigoSeguranca, Double limite,
                         Calendar dataCriacao, Calendar dataValidade) {
        this.cpf = cpf;
        this.numeroBandeira = numeroBandeira;
        this.numeroBanco = numeroBanco;
        this.numeroContaCliente = numeroContaCliente;
        this.digitoVerificador = digitoVerificador;
        this.nomeCliente = nomeCliente;
        this.codigoSeguranca = codigoSeguranca;
        this.limite = limite;
        this.dataCriacao = dataCriacao;
        this.dataValidade = dataValidade;
    }

    public String getCpf() { return cpf; }
    public String getNumeroBandeira() { return numeroBandeira; }
    public String getNumeroBanco() { return numeroBanco; }
    public String getNumeroContaCliente() { return numeroContaCliente; }
    public String getDigitoVerificador() { return digitoVerificador; }
    public String getNomeCliente() { return nomeCliente; }
    public int getCodigoSeguranca() { return codigoSeguranca; }
    public Double getLimite() { return limite; }
    public double[] getFaturas() { return faturas; }
    public Calendar getDataCriacao() { return dataCriacao; }
    public Calendar getDataValidade() { return dataValidade; }

    public void setLimite(Double limite) { this.limite = limite; }
    public void setFaturas(double[] faturas) { this.faturas = faturas; }
    public void setDataValidade(Calendar dataValidade) { this.dataValidade = dataValidade; }

    // Formata o nome no cartão
    public String nomeFormatoCartao(String nome, String... sobrenomes) { 
        String nomeFormatado = nome.toUpperCase() + " ";
        for (int i = 0; i < sobrenomes.length; i++) {
            String sobrenomeFormatado = sobrenomes[i].toUpperCase();
            if (sobrenomeFormatado.startsWith("DE ") || sobrenomeFormatado.startsWith("DA ") ||
                sobrenomeFormatado.startsWith("DO ") || sobrenomeFormatado.startsWith("DAS ") ||
                sobrenomeFormatado.startsWith("DOS ")) {
                sobrenomeFormatado = sobrenomeFormatado.substring(sobrenomeFormatado.indexOf(" ") + 1);
            }
            if (i != sobrenomes.length - 1)
                nomeFormatado += sobrenomeFormatado.charAt(0) + ". ";
            else
                nomeFormatado += sobrenomeFormatado;
        }
        return nomeFormatado;
    }

    // Formata o número do cartão
    public String numeroFormatoCartao(String numeroBandeira, String numeroBanco, String numeroContaCliente,
                                      String digitoVerificador) {
        String numeroFormatado = numeroBandeira + numeroBanco + numeroContaCliente + digitoVerificador;
        StringBuilder numeroFinal = new StringBuilder();
        for (int i = 0; i < numeroFormatado.length(); i += 4) {
            if (i != 0) numeroFinal.append(" ");
            int fim = Math.min(i + 4, numeroFormatado.length());
            numeroFinal.append(numeroFormatado.substring(i, fim));
        }
        return numeroFinal.toString().toUpperCase();
    }

    // Data de vencimento
    public String dataVencimentoCartao(Calendar calendario) {
        Calendar validade = (Calendar) calendario.clone();
        validade.add(Calendar.YEAR, 5);
        setDataValidade(validade);

        int ano = validade.get(Calendar.YEAR);
        int mes = validade.get(Calendar.MONTH) + 1;
        int dia = validade.get(Calendar.DAY_OF_MONTH);

        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }

    // Compra à vista
    public void compraCredito(Double valorCompra) {
        if (valorCompra > limite) {
            JOptionPane.showMessageDialog(null,
                "A compra de R$ " + df.format(valorCompra) + " não pode ser efetuada.\n" +
                "Limite disponível: R$ " + df.format(limite),
                "Compra Recusada", JOptionPane.WARNING_MESSAGE);
        } else {
            faturas[0] += valorCompra;
            JOptionPane.showMessageDialog(null,
                "Compra efetuada com sucesso!\n" +
                "Valor da compra: R$ " + df.format(valorCompra) + "\n" +
                "Limite restante: R$ " + df.format(limite - valorCompra));
        }
    }

    // Compra parcelada
    public void compraCredito(Double valorCompra, int quantidadeParcelas) {
        if (valorCompra > limite) {
            JOptionPane.showMessageDialog(null,
                "A compra parcelada de R$ " + df.format(valorCompra) + " não pode ser efetuada.\n" +
                "Limite disponível: R$ " + df.format(limite),
                "Compra Recusada", JOptionPane.WARNING_MESSAGE);
        } else {
            double valorParcela = valorCompra / quantidadeParcelas;
            for (int i = 0; i < quantidadeParcelas; i++) {
                faturas[i] += valorParcela;
            }
            JOptionPane.showMessageDialog(null,
                "Compra parcelada em " + quantidadeParcelas + "x de R$ " + df.format(valorParcela) + "\n" +
                "Valor total: R$ " + df.format(valorCompra));
        }
    }

    // Pagamento
    public void Pagamento(Double valorPagamento) {
        int i = 0;
        while (valorPagamento > 0 && i < faturas.length) {
            if (valorPagamento >= faturas[i]) {
                valorPagamento -= faturas[i];
                faturas[i] = 0.0;
            } else {
                faturas[i] -= valorPagamento;
                valorPagamento = 0.0;
            }
            i++;
        }
        JOptionPane.showMessageDialog(null,
            "Pagamento realizado!\nValor restante não pago (se houver): R$ " + df.format(valorPagamento));
    }

    // Mostrar faturas
    public void mostraFaturas() {
        StringBuilder sb = new StringBuilder("---FATURAS---\n");
        for (int i = 0; i < faturas.length; i++) {
            sb.append("Mês ").append(i + 1).append(": R$ ").append(df.format(faturas[i])).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    // Compra parcelada com juros
    public void compraParceladaJuros(double valor, int quantidadeParcelas) {
        double juros = 0.05;
        StringBuilder sb = new StringBuilder("---FATURAS COM JUROS---\n");
        double valorParcela = valor / quantidadeParcelas;

        for (int i = 1; i <= quantidadeParcelas; i++) {
            double valorComJuros = valorParcela * (1 + juros);
            sb.append("Parcela ").append(i).append(": R$ ").append(df.format(valorComJuros)).append("\n");
            juros += 0.01;
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    }
}