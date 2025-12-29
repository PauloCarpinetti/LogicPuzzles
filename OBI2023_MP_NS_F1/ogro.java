import java.util.Scanner;

public class ogro {

    /*
     * Olimpíada Brasileira de Informática OBI2023
     * 
     * Modalidade Programação • Nível Sênior • Fase 1 • Questão Ogro
     * 
     * 12 a 14 de Junho de 2024
     */

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in); // Cria um objeto Scanner

        int cont = 0;
        int desdosEsquerda = 0;
        int desdosDireita = 0;

        while (cont == 0) {
            System.out.println("Qual o numero de dedos na mão esquerda? ");
            desdosEsquerda = leitor.nextInt(); // Lê o numero de dedos na mão esquerda
            if (desdosEsquerda < 0 || desdosEsquerda > 5) {
                 System.out.println("Digite um numero entre 0 e 5!" );
            } else {
                cont = 1;
            }

        }

        cont = 0;

        while (cont == 0) {
            System.out.println("Qual o numero de dedos na mão direita?");
            desdosDireita = leitor.nextInt(); // Lê o numero de dedos na mão direita
            if (desdosDireita < 0 || desdosDireita > 5) {
                 System.out.println("Digite um numero entre 0 e 5!" );
            } else if (desdosDireita == desdosEsquerda){
                 System.out.println("Digite numeros diferentes para as mãos!");
            } else {
                cont = 1;
            }
        }

        int resultado = 0;

        if (desdosEsquerda > desdosDireita) {
            resultado = desdosEsquerda + desdosDireita;
        } else {
            resultado = 2 * (desdosDireita - desdosEsquerda);
        }

        System.out.println("O resultado eh: " + resultado);

        leitor.close(); // Fecha o scanner

    }

}
