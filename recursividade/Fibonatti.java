package recursividade;

public class Fibonatti {
    public int calcular(int num){
        if(num == 0){
            return 0;
        }

        if(num == 1){
            return 1;
        }

        return calcular(num - 1) + calcular(num - 2);
    }
}
