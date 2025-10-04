/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.aps;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.io.IOException;
import java.util.Arrays;


/**
 *
 * @author julia
 */
public class Binaryins {

    public static void main(String[] args) throws IOException {
        int[] lista = Leitor.lerArquivo("C:/Users/Desktop.DESKTOP-K7274BU/Downloads/1000_numbers.txt");

        long inicio = System.nanoTime();
        binaryIns(lista);
        long fim = System.nanoTime();

        System.out.println("Binary Insertion Sort: " + (fim - inicio) / 1_000_000 + " ms");
    }

    private static void binaryIns(int[] lis) {
        int len = lis.length;

        for (int i = 1; i < len; i++) {
            int chave = lis[i];
            int p = binarySearch(lis, chave, 0, i - 1); 

            int j = i - 1;
            while (j >= p) {
                lis[j + 1] = lis[j];
                j--;
            }
            lis[p] = chave;

        }
    }

    private static int binarySearch(int[] list, int chave, int low, int high) {
        while (low <= high) { //se low é menor q high
            int mid = (low + high) / 2; //encontro o indice centro

            if (chave == list[mid]) { //se a chave é igual
                return mid + 1; //coloco o num na posição dps
            } else if (chave > list[mid]) {//chave maior que o elemento do meio
                low = mid + 1; //o low é dps dele, busco na metade direita
            } else {//se é menor
                high = mid - 1; //o high é antes do centro
            }
        }
        return low;
    }
}

