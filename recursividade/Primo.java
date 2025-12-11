package recursividade;

public class Primo {
    public boolean calcular(int n, int div){
        if(n <= 1){
            return false;
        }

        if(n == div){
            return true;
        }

        if(n % div == 0 ){
            return false;
        }

        return calcular( n, div + 1);


    }
}
