package arvore_alunos;

public class No {
    private Aluno aluno;
    public No esquerda;
    public No direita;

    public No(Aluno aluno) {
        this.aluno = aluno;
        this.esquerda = null;
        this.direita = null;
    }
    
    public Aluno getAluno() {
        return this.aluno;
    }
    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }


}
