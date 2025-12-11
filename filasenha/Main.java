package filasenha;

public class Main {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa("Joao", 26);
        Pessoa p2 = new Pessoa("Marcos", 19);
        Pessoa p3 = new Pessoa("Luiza", 23);
        Pessoa p4 = new Pessoa("Allana", 21);

        Fila f = new Fila();

        System.out.println(f.repartSen(p1));
        System.out.println(f.repartSen(p2));
        System.out.println(f.repartSen(p3));
        System.out.println(f.repartSen(p4));

        System.out.println("-------------------------------------------");
        System.out.println(f.chamaSenha());
        System.out.println(f.chamaSenha());
        System.out.println(f.chamaSenha());

        
    }
}
