package Meteoros;

import java.util.Scanner;

public class meteoros {

    public static boolean alturaOk(int y1, int y2){
        
        if (y1 > y2){
            System.out.println("Altura ok!");
            return true;
        } else {
            System.out.println("Altura invalida.");
            return false;
        }
    }

    public static boolean larguraOk(int x1, int x2){
        
        if (x1 < x2){
            System.out.println("Largura ok!");
            return true;
        } else {
            System.out.println("Largura invalida.");
            return false;
        }
    }

    public static int[][] superficieFazenda(int x1, int y1, int x2, int y2 ){

        int[][] fazenda = new int[y1 - y2][x2 - x1];

        return fazenda;
    }
    
    public static void main(String[] args) {
        
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite as coordenadas do ponto x e y do canto superior esquerdo: ");
        int x1 = leitor.nextInt();
        int y1 = leitor.nextInt();

        System.out.println("Digite as coordenadas do ponto x e y do canto inferior direito: ");
        int x2 = leitor.nextInt();
        int y2 = leitor.nextInt();

        alturaOk(y1, y2);
        larguraOk(x1, x2);
        System.out.println(y1 - y2);
        System.out.println(x2 - x1); 
        leitor.close();
    }
}
