package recursividade;

public class Fatorial {
    public int fatorar(int num){
        if(num == 0){
            return 1;
        }else{
            return num * fatorar( num -1);
        }
    }
}
