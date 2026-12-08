package com.example;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.Iterator;

public class Agenda {
    private String nome;
    private String telefone;
    private String email;

    public Agenda() {
        // Construtor vazio para operações gerais
    }

    public Agenda(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public void adiciona(ArrayList<Agenda> contatos) {
        int qtd = App.solicitarInteiro("Quantos contatos deseja adicionar?");
        for (int i = 0; i < qtd; i++) {
            contatos.add(new Agenda(
                    App.solicitarTexto("Nome:"),
                    App.solicitarTexto("Telefone:"),
                    App.solicitarTexto("Email:")
            ));
        }
        JOptionPane.showMessageDialog(null, qtd + " contato(s) adicionados com sucesso!");
    }

    public void atualizarContato(ArrayList<Agenda> contatos, String nome) {
        Agenda contatoEncontrado = null;
        for (Agenda c : contatos) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                contatoEncontrado = c;
                break;
            }
        }
        if (contatoEncontrado == null) {
            JOptionPane.showMessageDialog(null, "Contato não encontrado!");
            return;
        }

        int opcao;
        do {
            opcao = App.solicitarInteiro(
                    "O que deseja atualizar?\n" +
                    "1 - Nome\n2 - Telefone\n3 - Email\n4 - Voltar");
            switch (opcao) {
                case 1 -> contatoEncontrado.setNome(App.solicitarTexto("Novo nome:"));
                case 2 -> contatoEncontrado.setTelefone(App.solicitarTexto("Novo telefone:"));
                case 3 -> contatoEncontrado.setEmail(App.solicitarTexto("Novo email:"));
            }
        } while (opcao != 4);

        JOptionPane.showMessageDialog(null, "Contato atualizado com sucesso!");
    }

    public void remove(ArrayList<Agenda> contatos, String nome) {
        Iterator<Agenda> it = contatos.iterator();
        boolean encontrado = false;
        while (it.hasNext()) {
            if (it.next().getNome().equalsIgnoreCase(nome)) {
                it.remove();
                encontrado = true;
            }
        }
        JOptionPane.showMessageDialog(null, encontrado ? "Contato removido!" : "Contato não encontrado!");
    }

    public void exibir(ArrayList<Agenda> contatos, String nome) {
        for (Agenda c : contatos) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                JOptionPane.showMessageDialog(null,
                        "Nome: " + c.getNome() +
                        "\nTelefone: " + c.getTelefone() +
                        "\nEmail: " + c.getEmail());
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Contato não encontrado!");
    }

    public void exibirTudo(ArrayList<Agenda> contatos) {
        if (contatos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhum contato cadastrado!");
            return;
        }
        for (Agenda c : contatos) {
            JOptionPane.showMessageDialog(null,
                    "Nome: " + c.getNome() +
                    "\nTelefone: " + c.getTelefone() +
                    "\nEmail: " + c.getEmail());
        }
    }
}