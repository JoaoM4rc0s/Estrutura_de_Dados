package analiseAssintotica;

public class MaiorMenorNum {
    public void verificaVet(int vect[]){
        int maior = vect[0];
        int menor = vect[0];

        for(int i = 0; i < vect.length; i++){
            if(vect[i] > maior){
                maior = vect[i];
            }

            if(vect[i] < menor){
                menor = vect[i];
            }
        }

        System.out.println("Maior Numero: " + maior);
        System.out.println("Menor Numero: " + menor);
    }
}
