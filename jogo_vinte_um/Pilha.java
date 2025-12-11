package jogo_vinte_um;

public class Pilha {
    private int tamanho = 0;
    private Carta topo;

    public boolean isVazia(){
        return tamanho == 0;
    }

    public int getTamanho(){
        return tamanho;
    }

    public void push(Carta card){
        if(tamanho != 0){
            card.prox = topo;
        }

        topo = card;
        tamanho++;
    }

    public Carta pop() throws Exception{
        if(tamanho == 0){
            throw new Exception("Ainda não ha cartas");
        }

        Carta lastCard = topo;
        topo = topo.prox;
        tamanho--;
        return lastCard;
    }

}
