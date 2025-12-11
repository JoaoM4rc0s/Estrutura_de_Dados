package analiseAssintotica;

public class TresMaiores {
    public void verificaMaiores(int vet[]){
        int maior = vet[0];
        int maior2 = vet[0];
        int maior3 = vet[0];

        for(int i = 0; i < vet.length; i++){
            if(vet[i] > maior){
                maior = vet[i];
            }
        }

        for(int i = 0; i < vet.length; i++){
            if(vet[i] > maior2 && vet[i] != maior){
                maior2 = vet[i];
            }
        }

        for(int i = 0; i < vet.length; i++){
            if(vet[i] > maior3 && vet[i] != maior && vet[i] != maior2){
                maior3 = vet[i];
            }
        }

        System.out.println("Três Maiores: " + maior + " " + maior2 + " " + maior3);
    }
}
