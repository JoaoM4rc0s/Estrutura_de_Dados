package filaProfPaciente;

public class FilaPaciente {
    private No cabeca;
    private No cauda;
    private No elemento;
    int tamanho = 0;

    public boolean isVazia() {
        return tamanho == 0;
    }

    public void enfileirar(Paciente pac) {
        elemento = new No(pac, null);

        if (isVazia()) {
            cabeca = elemento;
            cauda = elemento;
        } else {
            cauda.proximo = elemento;
            cauda = elemento;
        }

        tamanho++;
    }

    public Paciente desenfileirar() throws Exception {
        if (isVazia()) {
            throw new Exception("Lista vazia!");
        }

        Paciente saindo = cabeca.paciente;
        cabeca = cabeca.proximo;
        tamanho--;
        return saindo;
    }
}
