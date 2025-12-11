package clientes_dupla_encad;

public class Cliente {
    private int codigo;
    private String nome;   
    private long telefone;

    public int getCodigo() {
        return this.codigo;
    }
    public void setCodigo(int cod) {
        this.codigo = cod;
    }

    public String getNome() {
        return this.nome;
    }
    public void setNome(String nm) {
        this.nome = nm;
    }

    public long getTelefone() {
        return this.telefone;
    }
    public void setTelefone(long tel) {
        this.telefone = tel;
    }


}
