package filaProfPaciente;

public class FilaProf {
    private No cabeca;
    private No cauda;
    private No elemento;
    int tamanho = 0;

    public boolean isVazia(){
        return tamanho == 0;
    }

    public void enfileirar(Professor pro){
        elemento = new No(pro, null);

        if(isVazia()){
            cabeca =  elemento;
            cauda = elemento;
        }else{
            cauda.proximo = elemento;
            cauda = elemento;
        }

        tamanho++;
    }

    public Professor desenfileirar()throws Exception{
        if(isVazia()){
            throw new Exception("Lista vazia!");
        }

        Professor saindo = cabeca.prof;
        cabeca = cabeca.proximo;
        tamanho--;
        return saindo;
    }
}
