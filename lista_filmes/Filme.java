package lista_filmes;

public class Filme {
    private int codigo;
    private String nome;
    private String genero;

    public Filme(int code, String nm, String gen){
        this.setCodigo(code);
        this.setNome(nm);
        this.setGenero(gen);
    }

    public int getCodigo() {
        return this.codigo;
    }
    public void setCodigo(int code) {
        this.codigo = code;
    }

    public String getNome() {
        return this.nome;
    }
    public void setNome(String nm) {
        this.nome = nm;
    }

    public String getGenero() {
        return this.genero;
    }
    public void setGenero(String gen) {
        this.genero = gen;
    }
}
