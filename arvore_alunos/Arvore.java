package arvore_alunos;

import org.w3c.dom.Node;

public class Arvore {
    public No raiz = null;

    public void inserir(Aluno al, No node) {
        if (node != null) {
            if (al.getMatricula() < node.getAluno().getMatricula()) {
                if (node.esquerda != null) {
                    inserir(al, node.esquerda);
                } else {
                    node.esquerda = new No(al);
                }
            } else {
                if (node.direita != null) {
                    inserir(al, node.direita);
                } else {
                    node.direita = new No(al);
                }
            }

        } else {
            raiz = new No(al);
        }
    }

    public void inOrdem(No node) {
        if (node != null) {
            inOrdem(node.esquerda);
            System.out.print(node.getAluno().getNome() + ", ");
            inOrdem(node.direita);
        }
    }

    public void preOrdem(No node) {
        if (node != null) {
            System.out.print(node.getAluno().getNome() + ", ");
            preOrdem(node.esquerda);
            preOrdem(node.direita);
        }
    }

    public void retornaMaior(No node) {
        if (node.direita == null) {
            System.out.println("Aluno com maior matricula: " + node.getAluno().getNome());
        } else {
            retornaMaior(node.direita);
        }
    }

    public void verificaAluno(No node, int mat) {
        if (node.getAluno().getMatricula() == mat) {
            System.out.println("Aluno está marticulado");
            return;
        }

        if (node.getAluno().getMatricula() > mat && node.esquerda != null) {
            verificaAluno(node.esquerda, mat);
        } else {

            if (node.getAluno().getMatricula() < mat && node.direita != null) {
                verificaAluno(node.direita, mat);
            } else {
                System.out.println("Aluno não encontrado!");
            }
        }

    }

    public No removeAluno(No node, int mat) {
        if (node == null) {
            return null;
        }

        if (mat < node.getAluno().getMatricula()) {
            node.esquerda = removeAluno(node.esquerda, mat);
        } else if (mat > node.getAluno().getMatricula()) {
            node.direita = removeAluno(node.direita, mat);
        } else {

            if (node.esquerda != null && node.direita != null) {
                try {

                    No menor = minimo(node.direita);
                    node.setAluno(menor.getAluno());
                    node.direita = removeMinimo(node.direita);

                } catch (Exception e) {
                    // TODO: handle exception
                }
            } else {
                if(node.esquerda != null){
                    node = node.esquerda;
                }else{
                    node = node.direita;
                }
            }
        }

        return node;
    }

    private No minimo(No node) throws Exception {
        if (node == null)
            throw new Exception("Raiz nula");
        if (node.esquerda != null)
            return minimo(node.esquerda);
        else
            return node;
    }

    private No removeMinimo(No node) throws Exception {
        if (node == null)
            throw new Exception("Raiz nula");
        else if (node.esquerda != null) {
            node.esquerda = (removeMinimo(node.esquerda));
            return node;
        } else {
            return node.direita;
        }
    }
}
