/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.aps;

/**
 *
 * @author Desktop
 */
public class InsertionSort {

    public static void main(String[] args) { 
        int[] numeros = Leitor.lerArquivo("C:\\Users\\Desktop.DESKTOP-K7274BU\\Downloads\\1000_numbers.txt");

        long inicio = System.nanoTime();
        insertionSort(numeros);
        long fim = System.nanoTime();

        System.out.println("InsertionSort: " + (fim - inicio) / 1_000_000 + " ms");

    }
    
        public static void insertionSort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int valorAtual = array[i];
            int j = i - 1;

            while (j >= 0 && array[j] > valorAtual) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = valorAtual;
        }
    }
}
