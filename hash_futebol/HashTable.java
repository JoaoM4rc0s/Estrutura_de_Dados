package hash_futebol;

public class HashTable {
    private final int M = 5;
    private Lista[] tabela = (Lista[]) new Lista[M];

    private int hash(int chave){
        int hash = 0;

        String chv = String.valueOf(chave);

        for(int i = 0; i < chv.length(); i++){
            hash = (23 * hash + chv.charAt(i) ) % M;
        }

        return hash;
    }

    public void put(Time t){
        int hash = hash(t.getCodigo());

        if(tabela[hash] == null){
            tabela[hash] = new Lista();
        }

        boolean achou =false;

        for(int i = 0; i < tabela[hash].getTamanho(); i++){
            if(tabela[hash].get(i+1).getCodigo() == t.getCodigo()){
                achou = true;
            }
        }

        if(!achou){
            tabela[hash].add(t);
        }
    }

    public Time remove(int chave){
        int hash = hash(chave);

        if(tabela[hash] != null){
            for(int i = 0; i < tabela[hash].getTamanho(); i++){
                if(tabela[hash].get(i+1).getCodigo() == chave){
                    try {
                        Time saindo = tabela[hash].remove(i+1);

                        if(tabela[hash].getTamanho() == 0){
                            tabela[hash] = null;
                        }

                        return saindo;
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            }
        }


        return null;
    }

    public void status() {
        for (int i = 0; i < tabela.length; i++) {
            if (tabela[i] != null) {
                System.out.printf("Posição %d tem os times: \n", i);
                
                for (int j = 0; j < tabela[i].getTamanho(); j++) {
                    System.out.println(tabela[i].get(j+1).getNome());
                }
            } else {
                System.out.printf("Posição %d está vazia: \n", i);
            }
        }
    }
}
