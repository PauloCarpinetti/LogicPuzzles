package OBI2025_MP;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class frutas {
    
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Qual o valor em reais? ");
        int valorReais = leitor.nextInt();

        System.out.println("Qual o numero de frutas na lista? ");
        int numFrutasLista = leitor.nextInt();

        int[] matrizFrutas = new int[numFrutasLista];

        for(int i = 0; i < numFrutasLista; i++){
            System.out.println("Qual o valor da fruta " + (i + 1) + " ?");
            int valorFruta = leitor.nextInt();
            matrizFrutas[i] = valorFruta;
        }

        Map<Integer, List<Integer>> mapaFrutas = new HashMap<>();

         
        leitor.close();
    }
}
