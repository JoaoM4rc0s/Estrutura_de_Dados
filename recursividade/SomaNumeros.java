package recursividade;

public class SomaNumeros {
    public int somarNum(int n, int total){
        if(n % 10 == 0){
            return total;
        }

        total += n % 10;
        
        return somarNum(n / 10, total);
    }
}
