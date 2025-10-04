/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aps;

import java.io.*;
import java.util.*;
public class Leitor {
    public static int[] lerArquivo(String arquivo) {
        try {
            Scanner s = new Scanner(new File(arquivo));
            List<Integer> numeros = new ArrayList<>();

            while (s.hasNextInt()) {
                numeros.add(s.nextInt());
            }
            s.close();
            int[] array_numeros = new int[numeros.size()];
            for (int i = 0; i < numeros.size(); i++) {
                array_numeros[i] = numeros.get(i);
            }
            return array_numeros;
            
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado: " + arquivo);
            return new int[0];
        }
    }
    
}
