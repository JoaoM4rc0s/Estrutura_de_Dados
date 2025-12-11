package recursividade;

public class PotenciaDois {
    public int potenciar(int n){
        if(n == 0){
            return 1;
        }

        return  2*  potenciar( n - 1);
    }
}
