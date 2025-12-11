package jogo_vinte_um;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Pilha p = new Pilha();
        boolean parar = false;
        int comeco, numero;
        int potucao = 0;
        Random aleatorio = new Random();

        System.out.println(" ----- Jogo de Cartas 21 ------ ");
        System.out.println("  ");
        System.out.println(" Começando com o jogador 1");
        System.out.println(" Vamos começar? Digite 1:  ");
        comeco = teclado.nextInt();

        while (!parar) {
            numero = aleatorio.nextInt(10);

            Carta card = new Carta(numero, null);
            p.push(card);
            
            potucao += card.valor;

            System.out.println("Carta: " + card.valor);
            System.out.println("   ");
            System.out.println("Potuação atual: " + potucao);
            System.out.println("  ");
            System.out.println("Deseja continuar: 1-Sim  2-Não");
            comeco = teclado.nextInt();

            if(comeco == 1){
                if(potucao > 21){
                    potucao -= 10;
                }
                parar = false;
            }

            if(comeco == 2){
                parar = true;
            }


        }

        System.out.println("Pontuação: " + potucao);

        teclado.close();
    }
}
