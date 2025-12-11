package filapilha;

public class Pilha {
    Pessoa topo;
    Pessoa elemento;
    int tamanho = 0;

    public boolean isVazia(){
        return tamanho == 0;
    }

    public void push(Pessoa p){
        elemento = p;

        if(isVazia()){
            topo = p;
        }else{
            p.proximo = topo.proximo;
            topo = p;
        }

        tamanho++;
    }

    public Pessoa pop() throws Exception{
        if(isVazia()){
            throw new Exception("Pilha vazia!");
        }

        Pessoa saindo = topo;
        topo = topo.proximo;
        tamanho--;
        return saindo;
    }
}
