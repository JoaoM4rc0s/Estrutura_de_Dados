package filapilha;

public class Fila {
    Pessoa cabeca;
    Pessoa cauda;
    Pessoa elemento;
    int tamanho = 0;

    public boolean isVazia(){
        return tamanho == 0;
    }

    public void enfileirar(Pessoa p){
        elemento = p;

        if(isVazia()){
            cabeca = elemento;
            cauda = elemento;
        }else{
            cauda.proximo = elemento;
            cauda = elemento;
        }

        tamanho++;
    }

    public Pessoa desenfileirar() throws Exception{
        if(isVazia()){
            throw new Exception("Fila vazia!");
        }

        Pessoa saindo = cabeca;
        cabeca = cabeca.proximo;
        tamanho--;

        if(tamanho == 1){
            cauda = cabeca;
        }

        return saindo;

    }

    public Fila reverte() throws Exception{
        if(isVazia()){
            throw new Exception("Lista Vazia!");
        }
        Fila f = new Fila();

        Pilha p = new Pilha();

        while (!this.isVazia()) {
            Pessoa empilhando = null;
            try {
                empilhando = this.desenfileirar();
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            p.push(empilhando);

        }

        while (!p.isVazia()) {
            Pessoa enfileirando = null;
            try {
                enfileirando = p.pop();
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            f.enfileirar(enfileirando);
        }

        return f;

    }
}
