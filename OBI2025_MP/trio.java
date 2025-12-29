package OBI2025_MP;

import java.util.Scanner;

public class trio {

    public static boolean isPossible(int a, int b, int c){
        return a + b > c && a + c > b && b + c > a;
    }
    
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Qual o numero de palitos? ");
        int numPalitos = leitor.nextInt();

        int[] matrizPalitos = new int[numPalitos];

        int numPossiveis = 0;

        for(int i = 0; i < numPalitos; i++){
            System.out.println("Qual a medida do palito " + (i + 1) + " ?");
            int medidaPalito = leitor.nextInt();
            matrizPalitos[i] = medidaPalito;
        }

        for(int i = 0; i < numPalitos; i++){
            for(int j = i + 1; j < numPalitos; j++){
                for(int k = j + 1; k < numPalitos; k++){
                    if(isPossible(matrizPalitos[i], matrizPalitos[j], matrizPalitos[k])){
                        System.out.println("Trios: " + (i + 1) + ", " + (j + 1) + ", " + (k + 1) + ".");
                        numPossiveis++;
                    }
                }
            }
        }

        System.out.println("Numero de possiveis trios: " + numPossiveis + ".");

        leitor.close();
    }
}
