import java.util.Scanner;

public class EscadaDeDegraus {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o número de degraus da escada: ");
        int n = scanner.nextInt();

        // Chama a função recursiva e armazena o resultado
        int numeroDeFormas = calcularFormas(n);

        System.out.println("Para uma escada de " + n + " degraus, existem " + numeroDeFormas + " formas diferentes de chegar ao topo.");
        
        scanner.close();
        
        // Exemplo do enunciado para verificação
        System.out.println("\n--- Verificação com o exemplo (n=3) ---");
        System.out.println("Formas para n=3: " + calcularFormas(3)); // Deve imprimir 3
    }

    /**
     * Função recursiva que calcula o número de formas de subir uma escada com 'n' degraus,
     * podendo dar passos de 1 ou 2 degraus.
     *
     * @param n O número de degraus restantes para subir (o topo da escada).
     * @return O número total de formas distintas de chegar ao topo.
     */
    public static int calcularFormas(int n) {
        // CASO BASE 1: Se n for 0, significa que chegamos exatamente ao topo.
        // Isso conta como 1 forma bem-sucedida de terminar o percurso.
        if (n == 0) {
            return 1;
        }

        // CASO BASE 2: Se n for negativo, significa que passamos do topo.
        // Esse caminho não é válido, então retornamos 0 formas.
        if (n < 0) {
            return 0;
        }

        // PASSO RECURSIVO:
        // O total de formas é a soma das formas de chegar aqui a partir de (n-1) degraus
        // e as formas de chegar aqui a partir de (n-2) degraus.
        return calcularFormas(n - 1) + calcularFormas(n - 2);
    }
}