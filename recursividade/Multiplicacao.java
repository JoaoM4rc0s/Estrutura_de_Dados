package recursividade;

public class Multiplicacao {
    public int somar(int n, int n2){
        if(n2 == 0){
            return 0;
        }

        if(n2 == 1){
           return n; 
        }

        return n + somar(n, n2-1);
    }
}
