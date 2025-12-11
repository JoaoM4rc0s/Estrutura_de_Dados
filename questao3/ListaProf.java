package questao3;

public class ListaProf {
    private No cabeca = new No();
    private No ultimo = cabeca;
    private No elemento;
    private int tamanho = 0;

    public int getTamanho() {
        return this.tamanho;
    }

    public void addInicio(Professor p) {
        elemento = new No(null, p);
        if (this.tamanho == 0) {
            cabeca.proximo = elemento;
            ultimo = elemento;
            tamanho++;
        } else {
            elemento.proximo = cabeca.proximo;
            cabeca.proximo = elemento;
            tamanho++;
        }
    }

    public void addFim(Professor p) {
        if (this.tamanho == 0) {
            addInicio(p);
        } else {
            elemento = new No(null, p);
            ultimo.proximo = elemento;
            ultimo = elemento;
            tamanho++;
        }
    }

    public void addMeio(int pos, Professor p) {
        if (this.tamanho == 0 || pos == 1) {
            addInicio(p);
        }else

        if (pos >= this.tamanho) {
            addFim(p);
        } else {
            elemento = new No(null, p);
            No el = cabeca.proximo;
            for (int i = 1; i < pos-1; i++) {
                el = el.proximo;
            }

            elemento.proximo = el.proximo;
            el.proximo = elemento;
            tamanho++;

        }
    }

    public void removeInicio() {
        if (this.tamanho == 0) {
            System.out.println("Lista Vazia!");
        } else {
            cabeca.proximo = cabeca.proximo.proximo;
            tamanho--;
        }
    }

    public void removeFim() {
        if (this.tamanho == 0) {
            System.out.println("Lista Vazia!");
        } else {
            No el = cabeca.proximo;
            for (int i = 0; i < this.tamanho - 1; i++) {
                el = el.proximo;
            }

            el.proximo = null;
            ultimo = el;
            tamanho--;
        }
    }

    public void removeMeio(int pos) {
        No el = cabeca.proximo;
        for (int i = 1; i < pos - 1; i++) {
            el = el.proximo;
        }

        el.proximo = el.proximo.proximo;
        tamanho--;
    }

    public void showLista() {
        No el = cabeca.proximo;
        while(el != null){
            System.out.println(el.elemento.nome);

            el = el.proximo;
        }
    }

}
