package analiseAssintotica;

public class EncontrarNum {
    public boolean procurarNum(int vet[], int uPos, int ini, int x){
        int med =  ((uPos - ini)/2) + ini;

        if(ini > uPos){
            return false;
        }

        if(vet[med] == x ){
            return true;
        }

        if(x > vet[med]){
            return procurarNum(vet, uPos, (med + 1), x);
        }else{
            return procurarNum(vet, (med - 1), ini, x);
        }
    }
}
