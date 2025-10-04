/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ex03;
import java.util.Arrays;
/**
 *
 * @author Luquinhas
 */
        
public class Ex03 {

    public static void main(String[] args) {
       // 1. Vetor de teste que será invertido
        int[] meuVetor = {10, 20, 30, 40, 50};
        System.out.println("Vetor original: " + Arrays.toString(meuVetor));
        inverter(meuVetor);
        System.out.println("Vetor invertido: " + Arrays.toString(meuVetor));
        
        
        
        // 2. Criando e utilizando um vetor vazio
        int[] vetorVazio = {};
        System.out.println("Vetor vazio original: " + Arrays.toString(vetorVazio));
        
        // Chamando a mesma função com o vetor vazio
        inverter(vetorVazio);
        
        System.out.println("Vetor vazio após a função: " + Arrays.toString(vetorVazio));
    }

    /**
     * Função pública ("wrapper") que inicia o processo de inversão.
     * Ela lida com casos de borda como vetores nulos, vazios ou com um só elemento.
     */
    public static void inverter(int[] vetor) {
        if (vetor == null || vetor.length <= 1) {
            System.out.println("(O vetor é nulo, vazio ou unitário. Nenhuma ação é necessária.)");
            return;
        }
        inverterRecursivo(vetor, 0, vetor.length - 1);
    }

    /**
     * A função recursiva privada que realiza a inversão "in-place".
     */
    private static void inverterRecursivo(int[] vetor, int inicio, int fim) {
        // Caso Base
        if (inicio >= fim) {
            return;
        }

        // Passo Recursivo
        int temp = vetor[inicio];
        vetor[inicio] = vetor[fim];
        vetor[fim] = temp;
        inverterRecursivo(vetor, inicio + 1, fim - 1);
    }
}
