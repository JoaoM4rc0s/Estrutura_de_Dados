package cadstro_veiculos;

public class No {
    public No proximo;
    public Veiculo elemento;

    public No(No prox, Veiculo elemen){
        this.proximo = prox;
        this.elemento = elemen;
    }

    public No(){
        this.proximo = null;
        this.elemento = null;
    }
}
