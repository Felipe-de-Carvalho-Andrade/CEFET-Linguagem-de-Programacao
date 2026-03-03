package com.example;

import java.io.*;
import java.util.ArrayList;

public class TurmaData {
    private static final String CAMINHO_TESTE = "{caminho da pasta}\\teste.dat";
    private static final String CAMINHO_APROVADO = "{caminho da pasta}\\Aprovados.dat";
    private static final String CAMINHO_REPORVADO = "{caminho da pasta}\\Reprovados.dat";
    private static final String CAMINHO_MELHOR_ALUNO = "{caminho da pasta}\\MelhorAluno.dat";
    public void salvar(Turma turma) {
        try {
            ObjectOutputStream file = new ObjectOutputStream(
                new FileOutputStream(CAMINHO_TESTE));

            file.writeObject(turma);        
            file.close();

            System.out.println("Arquivo salvo com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo!");
            e.printStackTrace();
        }
    }
    public Turma carregar() {
        try {
            ObjectInputStream file = new ObjectInputStream
            (new FileInputStream(CAMINHO_TESTE));

            Turma turma = (Turma) file.readObject();
            file.close();

            System.out.println("Arquivo carregado com sucesso!");

            return turma;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao carregar o arquivo!");
            e.printStackTrace();
            
            return null;
        }
    }
    public void identificaAprovadosReprovados(Turma turma) {
        try {
            ObjectOutputStream file01 = new ObjectOutputStream
            (new FileOutputStream(CAMINHO_APROVADO));
            ObjectOutputStream file02 = new ObjectOutputStream
            (new FileOutputStream(CAMINHO_REPORVADO));
            
            ArrayList<Aluno> aprovados = new ArrayList<>();
            ArrayList<Aluno> reprovados = new ArrayList<>();

            for (Aluno aluno : turma.getAlunos()) {
                if (aluno.getNotaPOOPratica() > 60 && aluno.getNotaPOOteorica() > 60) 
                    aprovados.add(aluno);
                else 
                    reprovados.add(aluno);
                     
                file01.writeObject(aprovados);
                file02.writeObject(reprovados);
            }
            file01.close();
            file02.close();

            System.out.println("Arquivo salvo com sucesso!");            
        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo!");
            e.printStackTrace();    
        }
    }
    public void salvaMelhorAluno(Turma turma) {
        try {
            DataOutputStream file = new DataOutputStream
            (new FileOutputStream(CAMINHO_MELHOR_ALUNO));

            Aluno melhorAluno = null;
            double maiorMedia = 0;
    
            for (Aluno aluno : turma.getAlunos()) {
                double media = (aluno.getNotaPOOPratica() + aluno.getNotaPOOteorica()) / 2;
                if (media > maiorMedia) {
                    maiorMedia = media;
                    melhorAluno = aluno;
                }
            }
            file.writeUTF(melhorAluno.getrA());
            file.writeUTF(melhorAluno.getNome());
            file.writeDouble(maiorMedia);

            file.close();

            System.out.println("Arquivo salvo com sucesso!");            
        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo!");
            e.printStackTrace();    
        }
    }
}
