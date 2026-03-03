package com.example;

import java.io.*;
import java.util.*;
import javax.swing.JOptionPane;

public class Urna {
    private ArrayList<Eleitor> eleitores = new ArrayList<>();
    private ArrayList<Candidato> candidatos = new ArrayList<>();
    private static final String CAMINHO_ELEITORES = "{caminho da pasta}\\Eleitores.dat";
    private static final String CAMINHO_CANDIDATOS = "{caminho da pasta}\\Candidatos.dat";
    private static final String CAMINHO_VOTOS = "{caminho da pasta}\\EleitoresQueVotaram.dat";

    // Construtor
    public Urna() {
        // Limpar arquivo de votos a cada execução
        try {
            new FileWriter(CAMINHO_VOTOS, false).close(); // false sobrescreve e limpa
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Mostrar candidatos antes do voto
    private String mostrarCandidatos() {
        StringBuilder sb = new StringBuilder();
        sb.append("Candidatos disponíveis:\n");
        for (Candidato c : candidatos) {
            sb.append(c.getNumeroCandidato()).append(" - ").append(c.getNome()).append("\n");
        }
        sb.append("Digite o número do candidato ou '-1' para voto em branco:");
        return sb.toString();
    }

    public void voto() {
        try {
            String titulo = JOptionPane.showInputDialog("Digite seu Título de Eleitor:");
            if (!verificaEleitor(titulo)) {
                JOptionPane.showMessageDialog(null, "Eleitor inválido ou já votou!");
                return;
            }

            String escolha = JOptionPane.showInputDialog(mostrarCandidatos());
            if (escolha.equals("-1")) {
                JOptionPane.showMessageDialog(null, "Voto em branco registrado!");
            } else if (verificaCandidato(escolha)) {
                for (Candidato c : candidatos) {
                    if (c.getNumeroCandidato().equals(escolha)) {
                        c.setQuantidadeVotos(c.getQuantidadeVotos() + 1);
                        JOptionPane.showMessageDialog(null, "Voto realizado com sucesso para " + c.getNome() + "!");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "Número de candidato inválido!");
                return;
            }

            // Registrar eleitor que votou
            BufferedWriter file = new BufferedWriter(new FileWriter(CAMINHO_VOTOS, true)); // append = true
            file.write(titulo);
            file.newLine();
            file.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean verificaCandidato(String numero) {
        for (Candidato c : candidatos) {
            if (c.getNumeroCandidato().equals(numero)) return true;
        }
        return false;
    }

    public boolean verificaEleitor(String titulo) {
        try {
            File file = new File(CAMINHO_VOTOS);
            if (!file.exists()) file.createNewFile();

            BufferedReader br = new BufferedReader(new FileReader(file));
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.equals(titulo)) {
                    br.close();
                    return false; // Já votou
                }
            }
            br.close();

            for (Eleitor e : eleitores) {
                if (e.getTituloEleitor().equals(titulo)) return true;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void salvarEleitores(ArrayList<Eleitor> lista) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(CAMINHO_ELEITORES, false));
            oos.writeObject(lista);
            oos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void salvarCandidatos(ArrayList<Candidato> lista) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(CAMINHO_CANDIDATOS, false));
            oos.writeObject(lista);
            oos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void carregarEleitores() {
        try {
            File file = new File(CAMINHO_ELEITORES);
            if (!file.exists()) return;
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
            eleitores = (ArrayList<Eleitor>) ois.readObject();
            ois.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void carregarCandidatos() {
        try {
            File file = new File(CAMINHO_CANDIDATOS);
            if (!file.exists()) return;
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
            candidatos = (ArrayList<Candidato>) ois.readObject();
            ois.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void apurar() {
        int maxVotos = -1;
        ArrayList<Candidato> vencedores = new ArrayList<>();
        System.out.println("\n--- RESULTADO FINAL ---");

        for (Candidato c : candidatos) {
            System.out.println(c.getNome() + " -> " + c.getQuantidadeVotos() + " votos");
            if (c.getQuantidadeVotos() > maxVotos) {
                maxVotos = c.getQuantidadeVotos();
                vencedores.clear();
                vencedores.add(c);
            } else if (c.getQuantidadeVotos() == maxVotos) {
                vencedores.add(c);
            }
        }

        if (!vencedores.isEmpty()) {
            if (vencedores.size() == 1) {
                System.out.println("\nCANDIDATO VENCEDOR: " + vencedores.get(0).getNome() +
                        " com " + vencedores.get(0).getQuantidadeVotos() + " votos!");
            } else {
                System.out.print("\nEMPATE ENTRE: ");
                for (Candidato c : vencedores) {
                    System.out.print(c.getNome() + " (" + c.getQuantidadeVotos() + " votos)  ");
                }
                System.out.println();
            }
        } else {
            System.out.println("Nenhum voto registrado.");
        }
    }
}