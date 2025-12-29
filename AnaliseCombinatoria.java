

public class AnaliseCombinatoria {
    
    // Método para calcular o fatorial de um número n
    public static long calcularFatorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("O fatorial não pode ser calculado para números negativos.");
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    // Método para calcular o número de permutações (Arranjos) P(n, k) = n! / (n-k)!
    public static long calcularPermutacao(int n, int k) {
        if (k < 0 || k > n) {
            throw new IllegalArgumentException("k deve estar entre 0 e n.");
        }
        return calcularFatorial(n) / calcularFatorial(n - k);
    }

    // Método para calcular o número de combinações C(n, k) = n! / (k!(n-k)!)
    public static long calcularCombinacao(int n, int k) {
        if (k < 0 || k > n) {
            throw new IllegalArgumentException("k deve estar entre 0 e n.");
        }
        return calcularFatorial(n) / (calcularFatorial(k) * calcularFatorial(n - k));
    }

    public static void main(String[] args) {
        int n = 4; // Exemplo: 4 elementos
        int k = 2; // Exemplo: Agrupamentos de 2 elementos

        // Calculando Permutações (Arranjos)
        long numPermutacoes = calcularPermutacao(n, k);
        System.out.println("Número de Permutações (Arranjos) de " + n + " elementos com " + k + " a " + k + ": " + numPermutacoes);
        // Ex: P(4, 2) = 4! / (4-2)! = 24 / 2 = 12

        // Calculando Combinações
        long numCombinacoes = calcularCombinacao(n, k);
        System.out.println("Número de Combinações de " + n + " elementos com " + k + " a " + k + ": " + numCombinacoes);
        // Ex: C(4, 2) = 4! / (2!(4-2)!) = 24 / (2 * 2) = 6
    }
}
