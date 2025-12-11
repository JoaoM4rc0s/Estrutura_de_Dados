package questao3;

public class No {
    public No proximo;
    public Professor elemento;

    public  No(No prox, Professor elem){
        this.proximo = prox;
        this.elemento = elem;
    }

    public  No(){
        this.proximo = null;
        this.elemento = null;
    }
}
