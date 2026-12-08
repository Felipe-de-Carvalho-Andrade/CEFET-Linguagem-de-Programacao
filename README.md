# Laboratório de Linguagem de Programação — CEFET-MG

25 módulos Maven independentes, um por aula prática da disciplina **Laboratório de Linguagem de Programação (LLP)**, do curso de Redes de Computadores do CEFET-MG. O conteúdo progride de Java básico (aulas 1–12) para interfaces gráficas com JavaFX (13–16, 23) e estruturas de dados/algoritmos (17–25): ordenação, pilhas, filas, árvores binárias e árvores balanceadas, com generics na última aula.

---

## Stack

Java, Maven, JavaFX/FXML, Swing, JFreeChart, JUnit (varia por módulo — ver `pom.xml` de cada aula).

---

## Estrutura

Projeto Maven independente por aula — cada `aula-NN/` tem seu próprio `pom.xml` e pode ser compilado sozinho.

`target/` (build do Maven) e `.vscode/` (configuração de editor) estão no `.gitignore` e não fazem parte deste repositório — rode `mvn clean package` dentro de cada módulo para gerá-los localmente.

| Módulo | Tema | Conteúdos principais |
|---|---|---|
| `aula-01` | Introdução ao Java | Entrada e saída com `JOptionPane`, operações matemáticas, estruturas condicionais e classe `Pessoa` |
| `aula-02` | Introdução à orientação a objetos | Cadastro de alunos e simulação de uma televisão |
| `aula-03` | Sistema de empréstimo de livros | Classes `Livro`, `Aluno` e `Emprestimo`; simulação de biblioteca |
| `aula-04` | Cartão de crédito I | Cadastro, registro de compras, pagamentos e fatura |
| `aula-05` | Cartão de crédito II | Compras parceladas, juros e controle de pagamentos |
| `aula-06` | Agenda e criptografia | Gerenciamento de contatos, Cifra de César e cifra numérica |
| `aula-07` | Simulação de vendedores | Classes `Freelancer` e `DireitosTrabalhistas`; cálculo de comissão e salário |
| `aula-08` | Sistema de ônibus | Cadastro de passageiros, ocupação e arrecadação |
| `aula-09` | Gestão de turmas | Classes `Turma` e `Aluno`, leitura e gravação de arquivos |
| `aula-10` | Urna eletrônica | Cadastro de candidatos e eleitores, votação e apuração |
| `aula-11` | Sistema bancário | Conta poupança, depósitos, saques e transferências |
| `aula-12` | Herança e interfaces | Hierarquia de animais, herança e polimorfismo |
| `aula-13` | Calculadora gráfica com JavaFX | Interface FXML e operações matemáticas |
| `aula-14` | Estimativa populacional com JavaFX | Dados de países da América do Sul e interface interativa |
| `aula-15` | Leitura de CSV com JavaFX | Importação e apresentação de dados em interface gráfica |
| `aula-16` | Simulador de TV com JavaFX | Controle de canal e volume e alteração de elementos visuais |
| `aula-17` | Benchmark de ordenação I | Bubble Sort, Selection Sort e Insertion Sort |
| `aula-18` | Benchmark de ordenação II | Inclusão do Shell Sort e comparação de desempenho |
| `aula-19` | Benchmark de ordenação III | Inclusão do Merge Sort e análise comparativa |
| `aula-20` | Benchmark de ordenação IV | Inclusão do Quick Sort e comparação entre algoritmos |
| `aula-21` | Pilhas e expressões | Validação de expressões parentizadas e operações com pilhas |
| `aula-22` | Listas e filas | Lista ligada e fila de atendimento com prioridade |
| `aula-23` | Árvores binárias com JavaFX | Estruturas de árvores, comparações e visualização gráfica |
| `aula-24` | Árvores SBB | Implementação de árvores SBB e comparação de desempenho com gráficos |
| `aula-25` | Generics | Implementação genérica de Bubble Sort para `Integer`, `Double` e `Character` |

Algumas aulas dependem de arquivo auxiliar específico: `aula-10` usa arquivos `.dat` da atividade de urna eletrônica, `aula-15` usa `titanic.csv` da atividade de leitura de CSV. Mantenha-os no caminho esperado pelo código ao executar os respectivos projetos.

---

## Como executar

Cada aula é um projeto Maven independente. Para executar os comandos, tenha o **JDK** e o **Maven** instalados e configurados no ambiente.

1. Entre no diretório da aula desejada:

   ```bash
   cd aula-01
   ```

2. Compile o projeto e execute os testes configurados:

   ```bash
   mvn clean test
   ```

3. Para gerar o pacote do projeto:

   ```bash
   mvn clean package
   ```

### Módulos com JavaFX

Os módulos `aula-13`, `aula-14`, `aula-15`, `aula-16` e `aula-23` possuem configuração do plugin Maven para JavaFX. Neles, a execução pode ser iniciada com:

```bash
mvn javafx:run
```

Execute o comando a partir do diretório do módulo correspondente.

---

## Autoria

Felipe de Carvalho Andrade.
