package opreracoesVetores;

public class Main {
    public class ImpressaoOrdenada {

    public static void imprimirOrdemCrescente(int[] vetor) {
        boolean[] impresso = new boolean[vetor.length]; // marca se já foi impresso

        for (int i = 0; i < vetor.length; i++) {
            int menor = Integer.MAX_VALUE;
            int indiceMenor = -1;

            // procurar o menor elemento que ainda não foi impresso
            for (int j = 0; j < vetor.length; j++) {
                if (!impresso[j] && vetor[j] < menor) {
                    menor = vetor[j];
                    indiceMenor = j;
                }
            }

            // imprime e marca como impresso
            if (indiceMenor != -1) {
                System.out.print(menor + " ");
                impresso[indiceMenor] = true;
            }
        }
    }

    public static void main(String[] args) {
        int[] numeros = {7, 2, 9, 1, 5, 2};
        System.out.println("Elementos em ordem crescente:");
        imprimirOrdemCrescente(numeros);
    }
}

}
