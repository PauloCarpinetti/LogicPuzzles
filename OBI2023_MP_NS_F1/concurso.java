import java.util.Arrays;
import java.util.Scanner;

    public class concurso {

        /*
         * Olimpíada Brasileira de Informática OBI2023
         * 
         * Modalidade Programação • Nível Sênior • Fase 1 • Questão Concurso
         * 
         * 12 a 14 de Junho de 2024
         */
        public static void main(String[] args) {
            Scanner leitor = new Scanner(System.in); // Cria um objeto Scanner
            System.out.println("Qual o numero de candidatos? ");
            int candidatos = leitor.nextInt(); // Lê o numero de candidatos

            System.out.println("Qual o numero de aprovados? ");
            int aprovados = leitor.nextInt(); // Lê o numero de candidatos que devem ser aprovados

            // Declara e cria a matriz unidimensional com o tamanho especificado
            int[] matrizAlunos = new int[candidatos];

            // Lê as notas dos candidatos e associa à matriz
            for (int i = 0; i < candidatos; i++) {

                System.out.println("Qual a nota do candidato " + (i + 1) + " ?");
                int nota = leitor.nextInt(); // Lê a nota dos candidatos
                matrizAlunos[i] = nota; // Associa a nota à matriz
            }

            // Crie uma cópia para não modificar o array original
            int[] arrayOrdenado = Arrays.copyOf(matrizAlunos, matrizAlunos.length);
            
            // Ordena o array em ordem crescente
            Arrays.sort(arrayOrdenado); 

            // Calcula a nota de corte
            int notaCorte = arrayOrdenado[arrayOrdenado.length - aprovados];

            // Exibição das informações
            System.out.println("Numero de candidatos: " + candidatos );
            System.out.println();
            System.out.println("Numero de aprovados: " + aprovados);
            System.out.println();
            // Notas dos alunos
            for (int i = 0; i < candidatos; i++) {
                System.out.println("Nota do candidato " + (i + 1) + " : " + matrizAlunos[i]);
            }
            System.out.println();
            System.out.println("Nota de corte: " + notaCorte);
            
            leitor.close(); // Fecha o scanner para evitar vazamento de recursos
        }
    }
