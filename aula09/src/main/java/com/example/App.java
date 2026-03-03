package com.example;

import java.io.IOException;

public class App {
    public static void main(String[] args) throws IOException {
        Aluno aluno01 = new Aluno("1111", "Ana", 60.00, 60.00);
        Aluno aluno02 = new Aluno("2222", "Bia", 90.00, 80.00);
        Aluno aluno03 = new Aluno("3333", "Clara", 70.00, 40.00);

        Turma turma = new Turma("Informática", "Manhã", "311");
        turma.setAlunos(aluno01); turma.setAlunos(aluno02); turma.setAlunos(aluno03);

        TurmaData turmaData = new TurmaData();

        turmaData.salvar(turma);
        turma = turmaData.carregar();
        
        turmaData.identificaAprovadosReprovados(turma);
        turmaData.salvaMelhorAluno(turma);
    }   
}