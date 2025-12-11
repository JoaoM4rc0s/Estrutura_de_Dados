package cadstro_veiculos;

public class ListaEncadeada {
    private No cabeca = new No();
    private No ultimo = cabeca;
    private No elemento;
    private int tamanho = 0;

    public void addInicio(Veiculo v) {
        elemento = new No(null, v);
        if (tamanho == 0) {
            cabeca.proximo = elemento;
            ultimo = elemento;
        } else {
            elemento.proximo = cabeca.proximo;
            cabeca.proximo = elemento;
        }
        tamanho++;
    }

    public void addFim(Veiculo v) {
        elemento = new No(null, v);
        if (tamanho == 0) {
            addInicio(v);
        } else {
            ultimo.proximo = elemento;
            ultimo = elemento;
            tamanho++;
        }

    }

    public void addMeio(Veiculo v, int pos) {
        elemento = new No(null, v);

        if (pos == 0) {
            addInicio(v);
            return;
        }

        if (pos > tamanho) {
            addFim(v);
            return;
        } else {
            No ant = cabeca.proximo;
            for (int i = 1; i < pos; i++) {
                ant = ant.proximo;
            }

            elemento.proximo = ant.proximo;
            ant.proximo = elemento;
            tamanho++;
        }
    }

    public int getTamanho() {
        return this.tamanho;
    }

    public void getElementos() {
        No el = cabeca.proximo;
        for (int i = 1; i <= tamanho; i++) {
            System.out.print("Placa: " + el.elemento.getPlaca() + ", ");
            System.out.print("Marca: "+ el.elemento.getMarca()  + ", ");
            System.out.print("Modelo: " + el.elemento.getModelo() + ", ");
            System.out.println("Valor: " + el.elemento.getValor());
            
            el = el.proximo;
        }
    }
}
