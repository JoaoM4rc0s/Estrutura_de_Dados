package furafila;

public class Main {

    public static void main(String[] args) {
        Pessoa p1 = new Pessoa("João", 14);
        Pessoa p2 = new Pessoa("Etevaldo", 43);
        Pessoa p3 = new Pessoa("Marcaurelio", 50);
        Pessoa p4 = new Pessoa("Valentina", 3);
        Pessoa p5 = new Pessoa("Nico", 83);
        Pessoa p6 = new Pessoa("Luiza", 23);
        Pessoa p7 = new Pessoa("Mateus", 20);
        Fila f = new Fila();

        try {
            f.enfileirar(p1);
            f.enfileirar(p2);
            f.enfileirar(p3);
        } catch (Exception e) {
        }
        System.out.println("-----------------------------------------");

        try {
            f.enfileirar(p4);
            f.enfileirar(p5);
            f.enfileirar(p6);
        } catch (Exception e) {
        }

        
        System.out.println("-----------------------------------------");

        try {
            f.furafila(p7);
        } catch (Exception e) {
        }

        // f.showFila();



        while(!f.isVazia()){
            try {
                String p = f.reverse().nome;

                System.out.println(p);
            } catch (Exception e) {
                // TODO: handle exception
            }  
            
        }

    }
}
