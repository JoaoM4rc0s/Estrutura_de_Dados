package clientes_dupla_encad;

public class ListaDuplaEncadeada {
    private No cabeca = new No();
    private No ultimo = cabeca;
    private No elemento;
    private int veryCod;

    private int tamanho = 0;

    public void addInicio(Cliente elem) {
        elemento = new No(null, null, elem);
        if (tamanho == 0) {
            cabeca.proximo = elemento;
            ultimo = elemento;
            veryCod = elem.getCodigo();

        } else {
            int elemCod = elem.getCodigo();
            if (elemCod < veryCod) {
                elemento.proximo = cabeca.proximo;
                elemento.anterior = cabeca;
                cabeca.proximo = elemento;
                tamanho++;
            } else {
                System.out.println("Adicionar em outro lugar");
            }

        }
    }

    public void addFim(Cliente elem) {
        if (tamanho == 0) {
            addInicio(elem);
        } else {
            elemento = new No(null, null, elem);
            int elemCod = elem.getCodigo();

            if (elemCod > veryCod) {
                ultimo.proximo = elemento;
                elemento.anterior = ultimo;
                ultimo = elemento;
                veryCod = elem.getCodigo();
                tamanho++;
            }else{
                System.out.println("Adicionar em outro lugar");
            }
        }

    }
}
