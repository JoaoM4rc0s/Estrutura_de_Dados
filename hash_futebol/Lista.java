package hash_futebol;

public class Lista {
    private No cabeca = new No();;
    private No ultimo = cabeca;
    private No elem;

    private int tamanho = 0;

    public int getTamanho() {
        return tamanho;
    }

    public boolean isVazia(){
        return tamanho == 0;
    }

    public void add(Time t){
        elem = new No(t);

        if(isVazia()){
            cabeca.proximo = elem;
            ultimo = elem;
        }else{
            ultimo.proximo = elem;
            ultimo = elem;
        }
        tamanho++;
    }

    public Time remove(int pos)throws Exception{
        if(isVazia()){
            throw new Exception("Lista vazia");
        }

        No p = cabeca;

        for(int i = 1; i < pos; i++){
            p = p.proximo;
        }

        Time removido = p.proximo.elemento;

        if (p.proximo == null) {
            ultimo = p;
        }

        tamanho--;

        return removido;

    }

    public Time get(int pos) {
        No p = cabeca;

        for(int i = 0; i < pos; i++){
            p = p.proximo;
        }

        return p.elemento;
    }
}
