package filasenha;

public class Fila {
    private final int MAX_SENHA = 50;
    private Pessoa[] fila = new Pessoa[MAX_SENHA];
    int tamanho = 0;
    int inicio = 0;
    int fim = 0;

    public boolean isCheia() {
        return tamanho == MAX_SENHA;
    }

    public boolean isVazia() {
        return tamanho == 0;
    }

    public String repartSen(Pessoa p) {
        if (isCheia()) {
            return "Não há senhas disponíveis!";
        }

        fila[fim] = p;
        fim++;
        tamanho++;

        return ("Senha-" + fim + ": " + p.nome);

    }

    public String chamaSenha() {
        if (isVazia()) {
            return "A Fila está vazia!";
        }

        Pessoa saindo = fila[inicio];
        inicio++;

        return ("Senha-" + inicio + ": " + saindo.nome);
    }
}
