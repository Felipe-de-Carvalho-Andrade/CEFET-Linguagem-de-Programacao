package com.example;

public class Criptografia {
    public String criptografar(int chave, String mensagem) {
        StringBuilder cript = new StringBuilder();
        mensagem = mensagem.toUpperCase();

        for (char c : mensagem.toCharArray()) {
            int valor = c + chave;
            if (valor > 'Z') valor -= 26;
            cript.append((char) valor);
        }
        return cript.toString();
    }

    public String descriptografar(int chave, String mensagem) {
        StringBuilder original = new StringBuilder();
        for (char c : mensagem.toCharArray()) {
            int valor = c - chave;
            if (valor < 'A') valor += 26;
            original.append((char) valor);
        }
        return original.toString();
    }

    public String criptografar02(int chave, String mensagem) {
        StringBuilder cript = new StringBuilder();
        mensagem = mensagem.toUpperCase();
        for (int i = 0; i < mensagem.length(); i++) {
            int valor = mensagem.charAt(i) - 64 + chave;
            cript.append(valor);
            if (i < mensagem.length() - 1) cript.append(" ");
        }
        return cript.toString();
    }

    public String descriptografar02(int chave, String mensagem) {
        StringBuilder original = new StringBuilder();
        String[] numeros = mensagem.split(" ");
        for (String n : numeros) {
            int valor = Integer.parseInt(n) + 64 - chave;
            original.append((char) valor);
        }
        return original.toString();
    }
}