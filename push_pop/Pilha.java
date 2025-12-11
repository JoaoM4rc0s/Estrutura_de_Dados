package push_pop;

import java.util.ArrayList;
import java.util.List;

public class Pilha {
    private List<Integer> pilha = new ArrayList<>();

    public void push(int valor) {
        pilha.add(valor);
    }

    public int pop() {
        if (isVazia())
            throw new RuntimeException("Pilha vazia");
        return pilha.remove(pilha.size() - 1);
    }

    public int top() {
        if (isVazia())
            throw new RuntimeException("Pilha vazia");
        return pilha.get(pilha.size() - 1);
    }

    public boolean isVazia() {
        return pilha.isEmpty();
    }

    public int tamanho() {
        return pilha.size();
    }
}
