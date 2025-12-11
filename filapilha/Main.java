package filapilha;

public class Main {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa(1, "Antonio");
        Pessoa p2 = new Pessoa(2, "Leo");
        Pessoa p3 = new Pessoa(3, "Loham");
        Pessoa p4 = new Pessoa(4, "Rossini");

        Fila fila = new Fila();

        fila.enfileirar(p1);
        fila.enfileirar(p2);
        fila.enfileirar(p3);
        fila.enfileirar(p4);

        // while (!fila.isVazia()) {
        //     try {
        //         System.out.println(fila.desenfileirar().nome);
        //     } catch (Exception e) {
        //         // TODO Auto-generated catch block
        //         e.printStackTrace();
        //     }
        // }

        Fila f = new Fila();
        try {
            f = fila.reverte();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        while (!f.isVazia()) {
            try {
                System.out.println(f.desenfileirar().nome);
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }
}
