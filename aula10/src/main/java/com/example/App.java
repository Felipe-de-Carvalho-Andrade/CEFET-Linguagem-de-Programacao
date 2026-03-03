package com.example;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Candidato> listaCandidatos = new ArrayList<>();
        ArrayList<Eleitor> listaEleitores = new ArrayList<>();

        // Criando candidatos
        listaCandidatos.add(new Candidato("21", 0, "Alice Souza"));
        listaCandidatos.add(new Candidato("22", 0, "Bruno Lima"));
        listaCandidatos.add(new Candidato("23", 0, "Carla Mendes"));
        listaCandidatos.add(new Candidato("24", 0, "Diego Alves"));

        // Criando eleitores
        listaEleitores.add(new Eleitor("1001", "21", "Mariana"));
        listaEleitores.add(new Eleitor("1002", "22", "Fernando"));
        listaEleitores.add(new Eleitor("1003", "23", "Isabela"));
        listaEleitores.add(new Eleitor("1004", "24", "Lucas"));
        listaEleitores.add(new Eleitor("1005", "25", "Rafael"));
        listaEleitores.add(new Eleitor("1006", "26", "Camila"));
        listaEleitores.add(new Eleitor("1007", "27", "Gustavo"));
        listaEleitores.add(new Eleitor("1008", "28", "Sofia"));
        listaEleitores.add(new Eleitor("1009", "29", "Mateus"));
        listaEleitores.add(new Eleitor("1010", "30", "Laura"));

        // Criando a urna
        Urna urna = new Urna();
        urna.salvarEleitores(listaEleitores);
        urna.carregarEleitores();

        urna.salvarCandidatos(listaCandidatos);
        urna.carregarCandidatos();

        // Interação com votação
        int continuar;
        do {
            urna.voto();
            continuar = Integer.parseInt(
                javax.swing.JOptionPane.showInputDialog(
                    "Deseja realizar outro voto? \n1 - Sim \n0 - Não"
                )
            );
        } while (continuar == 1);

        // Apuração final
        urna.apurar();
    }
}