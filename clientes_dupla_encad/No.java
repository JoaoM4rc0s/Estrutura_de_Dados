package clientes_dupla_encad;

public class No {
    public No proximo;
    public No anterior;
    public Cliente elemento;

    public No(No prox, No ant, Cliente elemento){
        this.elemento = elemento;
        this.proximo = prox;
        this.anterior = ant;
    }

    public No(){
        this.elemento = null;
        this.proximo = null;
        this.anterior = null;
    }
}
