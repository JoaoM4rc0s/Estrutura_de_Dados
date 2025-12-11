package lista_filmes;

public class ListaFilme {
    private Filme[] filmes;
    private int ultimo = 0;
    private int tamanho = 10;

    public ListaFilme(){
        filmes = new Filme[tamanho];
    }

    public void add(Filme f){
        if(ultimo > filmes.length -1){
            System.out.println("A Lista está cheia!");
        }

        // Adiciona o filme na primeira posição
        if(ultimo == 0){
            filmes[0] = f;
            ultimo++; 
        }

        // Adiciona o filme na ultima posição disponìvel
        if(f.getCodigo() > filmes[ultimo-1].getCodigo()){
            filmes[ultimo] = f;
            ultimo++;
        }

        // Adiciona filme entre elementos
        if(ultimo > 0 && f.getCodigo() < filmes[ultimo -1].getCodigo()){
            for(int i = 0; i < ultimo; i++ ){
                if(f.getCodigo() <= filmes[i].getCodigo()){
                    for(int j = ultimo; j > i; j-- ){
                        filmes[j] = filmes[j-1];
                    }
                    
                    filmes[i] = f;
                    
                }
            } 

            ultimo++;
        }

    }

    public void excluir(int cod){
        if(ultimo == 0){
            System.out.println("Lista está vazia!");
        }

        // Exclui o primeiro da lista
        if(filmes[0].getCodigo() == cod){
            for(int i = 1; i < filmes.length; i++){
                filmes[i-1] = filmes[i];
            }

            ultimo--;
        }else if(filmes[ultimo - 1].getCodigo() == cod){ // Exclui o ultimo da lista
            ultimo--;
        }else{ // Exclui no meio da lista
            for(int i = 1; i < ultimo ; i++){
                if(filmes[i].getCodigo() == cod){
                    for(int j = i; j < (ultimo-1); j++){
                        filmes[j] = filmes[j+1];
                    }

                    ultimo--;
                }
            }
        }
    }

    public void buscar(String titulo){
        for(int i = 0; i < ultimo; i++ ){
            if(filmes[i].getNome().equals(titulo)){
                System.out.println(filmes[i].getNome());
            }
        }
    }

    public void showFilmes(){
        for(int i = 0; i < ultimo; i++){
            System.out.println(filmes[i].getNome());
        }
    }
}
