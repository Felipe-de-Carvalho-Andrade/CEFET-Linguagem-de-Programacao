package com.example.Item;

public class ArvoreBinaria {
    private static class No {
        Item reg;
        No esq, dir;
    }

    private No raiz;
    private int comparacoes = 0;

    public ArvoreBinaria() {
        this.raiz = null;
    }
    
    // Este método é responsável por iniciar uma pesquisa na árvore binária para encontrar um item específico, através
    // do método privado pesquisa(Item reg, No p).
    public Item pesquisa(Item reg) {
        this.comparacoes = 0; 
        return this.pesquisa(reg, this.raiz);
    }

    // Este método é responsável por inserir um novo item na árvore binária através do método 
    // privado insere(Item reg, No p).
    public void insere(Item reg) {
        this.raiz = this.insere(reg, this.raiz);
    }

    /*
        - Este é o método de pesquisa real que realiza a busca recursiva na árvore binária.
        - Se o nó atual (p) for nulo, significa que o item não foi encontrado, então retorna nulo.
        - Compara o item a ser pesquisado (reg) com o item no nó atual (p.reg) usando o método compara da classe Item.
        - Atualiza o contador de comparações.
        - Com base na comparação, decide se a pesquisa deve continuar à esquerda (p.esq) ou à direita (p.dir) na árvore.
        - Retorna o item se encontrado, caso contrário, continua a pesquisa recursivamente.
     */
    private Item pesquisa(Item reg, No p) {
        if (p == null)
            return null;
        int comp = reg.compara(p.reg);
        this.comparacoes++; 
        if (comp == 0)
            return p.reg;
        else if (comp < 0)
            return pesquisa(reg, p.esq);
        else
            return pesquisa(reg, p.dir);
    }

    /*  
        - Este é o método de inserção real que realiza a inserção recursiva na árvore binária.
        - Se o nó atual (p) for nulo, cria um novo nó e atribui o item a ele.
        - Compara o item a ser inserido (reg) com o item no nó atual (p.reg) usando o método compara da classe Item.
        - Com base na comparação, decide se a inserção deve ocorrer à esquerda (p.esq) ou à direita (p.dir) na árvore.
        - Retorna o nó atual após a inserção. 
    */
    public No insere(Item reg, No p) {
        if (p == null) {
            p = new No();
            p.reg = reg;
            p.esq = null;
            p.dir = null;
        } else if (reg.compara(p.reg) < 0)
            p.esq = insere(reg, p.esq);
        else if (reg.compara(p.reg) > 0)
            p.dir = insere(reg, p.dir);
        else
            return p;
        return p;
    }

    // Retorna o número total de comparações realizadas durante as operações de pesquisa na árvore binária.
    public int getComparacoes() {
        return this.comparacoes;
    }
}