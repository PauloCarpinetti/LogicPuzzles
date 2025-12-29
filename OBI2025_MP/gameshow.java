package OBI2025_MP;

import java.util.Scanner;

public class gameshow {

    public static int passoDireita(int i){
        i = (2 * i) + 1;
        return i;
    }

    public static int passoEsquerda(int i){
        i = (2 * i);
        return i;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in); 
        
        System.out.println("Qual o numero de passos? ");
        int numPassos = leitor.nextInt();

        String[] matrizPassos = new String[numPassos];

        for(int i = 0; i < numPassos; i++){
            System.out.println("Digite a direcao do passo " + (i + 1) + ":");
            String passo = leitor.next();
            matrizPassos[i] = passo;
        }

        int numSala = 1;

        for(String passo: matrizPassos){
            if(passo.equals("D")){
                numSala = passoDireita(numSala);
            } else if(passo.equals("E")){
                numSala = passoEsquerda(numSala);
            }
        }

        System.out.println();
        System.out.println("O numero da sala eh: " + numSala);
        System.out.println();
        leitor.close();
    }
}
