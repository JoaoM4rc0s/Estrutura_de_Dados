package hash_futebol;

public class No {
    public No proximo;
    public Time elemento;

    public No(){
        this.proximo = null;
        this.elemento = null;
    }

    public No(Time el){
        this.proximo = null;
        this.elemento = el;
    }
}
