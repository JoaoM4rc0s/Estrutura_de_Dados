package analiseAssintotica;

public class Main {
    public static void main(String[] args) {
        int vet[] = {1, 2, 3, 4, 5, 6, 7, 8};

        // MaiorMenorNum mmn = new MaiorMenorNum();
        // mmn.verificaVet(vet);

        // TresMaiores tm = new TresMaiores();
        // tm.verificaMaiores(vet);

        EncontrarNum ec = new EncontrarNum();
        System.out.println(ec.procurarNum(vet, vet.length -1 , 0, 7));
    }
}
