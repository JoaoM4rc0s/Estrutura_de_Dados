package filapilha;

public class Pessoa {
    int cpf;
    String nome;
    Pessoa proximo;

    public Pessoa(int cpf, String nm){
        this.cpf = cpf;
        this.nome = nm;
    }
}
