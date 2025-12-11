package push_pop;

public class Chefe {
    Pilha p = new Pilha();

    public void organizar(int[] condicao, int[] vagao) {
        int topoCond = 0; // índice da condição (ordem desejada)
        int tamanhoVagao = vagao.length;

        // Percorre cada vagão de entrada
        for (int i = 0; i < tamanhoVagao; i++) {
            // Empilha o vagão atual
            p.push(vagao[i]);

            // Enquanto o topo da pilha for igual ao próximo número da condição
            while (!p.isVazia() && p.top() == condicao[topoCond]) {
                p.pop(); // remove o topo
                topoCond++; // avança para o próximo número desejado
            }
        }

        // Se a pilha estiver vazia, foi possível organizar
        if (p.isVazia()) {
            System.out.println("Sim");
        } else {
            System.out.println("Não");
        }
    }
}
