package com.example.Item;

public class ArvoreSBB {    
    
    private static class No {
        Item reg;
        No esq, dir;
        byte incE, incD;
    }   

    private static final byte Horizontal = 0;
    private static final byte Vertical  = 1;
    private No raiz;
    private boolean propSBB;
    private int comparacoes = 0;

    public ArvoreSBB() {
        this.raiz = null;
        this.propSBB = true;
    }

    public Item pesquisa(Item reg) {
        this.comparacoes = 0;
        return this.pesquisa(reg, this.raiz, null, false);
    }
    
    /*
        Este método pesquisa é utilizado para procurar um item na árvore. Ele inicia a pesquisa da 
        raiz (this.raiz) e realiza comparações para determinar se o item procurado (reg) é menor ou maior 
        que o item na posição atual.  
    */
    private Item pesquisa(Item reg, No p, No pai, boolean filhoEsq) {
        while (p != null) {
            this.comparacoes++;
    
            if (reg.compara(p.reg) < 0) {
                pai = p;
                p = p.esq;
                filhoEsq = true;
            } else if (reg.compara(p.reg) > 0) {
                pai = p;
                p = p.dir;
                filhoEsq = false;
            } else {
                return p.reg; 
            }
        }
    
        System.out.println("Elemento não encontrado");
        
        return null;
    }

    public void insere(Item reg) {
        this.raiz = this.insere(reg, null, this.raiz, true);
    }
    
    /*
        O método insere é responsável por adicionar um novo item à árvore. Ele chama o método privado insere, 
        que realiza a inserção recursiva. O método mantém a propriedade de balanceamento da árvore e faz ajustes 
        conforme necessário, usando as rotações EE, ED, DD, e DE, típicas em árvores SBB. Nas condições de if (reg.compara(filho.reg) < 0) 
        e if (reg.compara(filho.reg) > 0), a lógica de inserção na subárvore esquerda (esq) e na subárvore direita (dir) 
        está ausente no código fornecido, mas é comum nessas estruturas de árvores balanceadas. 
    */
    private No insere (Item reg, No pai, No filho, boolean filhoEsq) {
        if (filho == null) {
            filho = new No (); 
            filho.reg = reg;
            filho.incE = Vertical;
            filho.incD = Vertical;
            filho.esq = null; 
            filho.dir = null;

            if (pai != null) {
                if (filhoEsq) {
                    pai.incE = Horizontal;
                }  else {
                    pai.incD = Horizontal;
                }
            }
            this.propSBB = false;
        } else if (reg.compara(filho.reg) < 0) {
            filho.esq = insere(reg, filho, filho.esq, true);

            if (!this.propSBB) {
                if (filho.incE == Horizontal) {
                    if (filho.esq.incE == Horizontal) 
                        filho = this.ee(filho);
                    if (pai != null) {
                        if (filhoEsq) 
                            pai.incE = Horizontal;
                        else
                            pai.incD = Horizontal;
                    }
                }
            } else if (filho.esq.incD == Horizontal) {
                filho = this.ed(filho);

                if (pai != null) {
                    if (filhoEsq) 
                        pai.incE = Horizontal;
                    else 
                        pai.incD = Horizontal;
                }
            } else {
                this.propSBB = true;
            }
        } else if (reg.compara(filho.reg) > 0) {
            filho.dir = insere(reg, filho, filho.dir, false);

            if (!this.propSBB) {
                if (filho.incD == Horizontal) {
                    if (filho.dir.incD == Horizontal) 
                        filho = this.dd(filho);
                    if (pai != null) {
                        if (filhoEsq) 
                            pai.incE = Horizontal;
                        else
                            pai.incD = Horizontal;
                    }
                }
            } else if (filho.dir.incE == Horizontal) {
                filho = this.de(filho);

                if (pai != null) {
                    if (filhoEsq) 
                        pai.incE = Horizontal;
                    else 
                        pai.incD = Horizontal;
                }
            } else {
                this.propSBB = true;
            }
        } else {
            this.propSBB = true;
        }

        return filho;
    }

    private No ee(No ap) {
        No ap1 = ap.esq;
        ap.esq = ap1.dir;
        ap1.dir = ap;
        ap1.incE = Vertical;
        ap.incE = Vertical;
        ap = ap1;

        return ap;
    }

    private No ed(No ap) {
        No ap1 = ap.esq;
        No ap2 = ap1.dir;
        ap1.incD = Vertical;
        ap.incE = Vertical;
        ap1.dir = ap2.esq;
        ap2.esq = ap1;
        ap.esq = ap2.dir;
        ap2.dir = ap;
        ap = ap2;

        return ap;
    }

    private No dd(No ap) {
        No ap1 = ap.dir;
        ap.dir = ap1.esq;
        ap1.esq = ap;
        ap1.incD = Vertical;
        ap.incD = Vertical;
        ap = ap1;

        return ap;
    }
    
    private No de(No ap) {
        No ap1 = ap.dir;
        No ap2 = ap1.esq;
        ap1.incE = Vertical;
        ap.incD = Vertical;
        ap1.esq = ap2.dir;
        ap2.dir = ap1;
        ap.dir = ap2.esq;
        ap2.esq = ap;
        ap = ap2;

        return ap;
    }

    public int getComparacoes() {
        return this.comparacoes;
    }
}