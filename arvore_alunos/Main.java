package arvore_alunos;

public class Main {
    public static void main(String[] args) {
        Aluno a1 = new Aluno(5, "João", "SI");
        Aluno a2 = new Aluno(2, "Pedro", "SI");
        Aluno a3 = new Aluno(1, "Filipe", "SI");
        Aluno a4 = new Aluno(3, "Erik", "SI");
        Aluno a5 = new Aluno(6, "Maria", "SI");
        Aluno a6 = new Aluno(9, "Isabela", "SI");
        Aluno a7 = new Aluno(7, "Mateus", "SI");

        Arvore ar = new Arvore();

        ar.inserir(a1, ar.raiz);
        ar.inserir(a2, ar.raiz);
        ar.inserir(a3, ar.raiz);
        ar.inserir(a4, ar.raiz);
        ar.inserir(a5, ar.raiz);
        ar.inserir(a6, ar.raiz);
        ar.inserir(a7, ar.raiz);

        ar.preOrdem(ar.raiz);
        System.out.println();
        System.out.println("---------------------------------");
        ar.retornaMaior(ar.raiz);
        System.out.println();
        System.out.println("---------------------------------");
        ar.removeAluno(ar.raiz, 6);
        System.out.println();
        System.out.println("---------------------------------");
        ar.preOrdem(ar.raiz);
    }
}
