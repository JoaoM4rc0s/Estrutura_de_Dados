package lista_filmes;

public class Main {
    public static void main(String[] args) {
        Filme f1 = new Filme(0, "Teste", "Ação");
        Filme f2 = new Filme(1, "Teste2", "Ação");
        Filme f3 = new Filme(2, "Teste3", "Ação");
        Filme f4 = new Filme(3, "Teste4", "Ação");
        Filme f6 = new Filme(4, "Teste5", "Ação");
        Filme f5 = new Filme(6, "Teste6", "Ação");
        Filme f7 = new Filme(5, "Teste5.1", "Ação");

        ListaFilme lf = new ListaFilme();
        lf.add(f1);
        lf.add(f2);
        lf.add(f3);
        lf.add(f4);
        lf.add(f5);
        lf.add(f6);
        lf.add(f7);

        lf.showFilmes();
        System.out.println("---------------------------");

        lf.excluir(4);

        lf.showFilmes();
        System.out.println("---------------------------");
        System.out.println("   ");

        lf.buscar("Teste2");
        lf.buscar("Teste5.1");
    }
}
