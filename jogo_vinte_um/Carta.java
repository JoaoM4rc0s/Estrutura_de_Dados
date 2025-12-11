package jogo_vinte_um;

public class Carta {
    int valor;
    Carta prox;

    public Carta(int val, Carta prox){
        this.valor = val;
        this.prox = null;
    }
}
