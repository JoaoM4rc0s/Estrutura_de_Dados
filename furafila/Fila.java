package furafila;

public class Fila {

    private final int TAM_MAX = 10;
    public Pessoa[] fila = new Pessoa[TAM_MAX];
    private int tamanho = 0;
    private int ini = 0;
    private int fim = 0;

    public boolean isVazia() {
        return tamanho < 0;
    }

    public boolean isCheia() {
        return tamanho == TAM_MAX;
    }

    public void enfileirar(Pessoa p) throws Exception {
        if (isCheia()) {
            throw new Exception("Fila Cheia!");
        }

        fila[fim] = p;
        fim++;

        if (fim == fila.length) {
            fim = 0;
        }

        tamanho++;
    }

    public Pessoa desenfileirar() throws Exception {
        if (isVazia()) {
            throw new Exception("Fila Vazia!");
        }

        Pessoa saindo = fila[ini];
        ini++;

        if (ini == TAM_MAX) {
            ini = 0;
        }

        tamanho--;
        return saindo;
    }

    public void furafila(Pessoa p) throws Exception {
        if (isCheia()) {
            throw new Exception("Não tem como furar fila!");
        }

        if (isVazia()) {
            try {
                this.enfileirar(p);
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        } else {
            if (ini == (TAM_MAX - 1)) {
                ini = 0;
                fila[ini] = p;
                tamanho++;
            } else if (ini == 0) {
                ini = TAM_MAX - 1;
                fila[ini] = p;
            } else {
                ini--;
                fila[ini] = p;
                tamanho++;
            }
        }

    }

    public Pessoa reverse() throws Exception{
        if (isVazia()) {
            throw new Exception("Fila Vazia!");
        }

        Pessoa saindo = fila[fim];
        fim--;

        if (fim < 0) {
            fim = TAM_MAX-1;
        }

        tamanho--;
        return saindo;
    }

    public void showFila() {
        while (!isVazia()) {
            try {
                System.out.println(this.desenfileirar().nome);
            } catch (Exception e) {
                
            }
        }
    }
}
