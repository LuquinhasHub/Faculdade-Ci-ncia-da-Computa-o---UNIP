/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.recursividade;

import java.util.Scanner;

/**
 *
 * @author Luquinhas
 */
public class Recursividade {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número inteiro e veja a contagem:");
        
       int numero  = scanner.nextInt();
       System.out.println("Iniciando a contagem em " + numero );
   
     IniciarContagem(numero);
     
     scanner.close();
        }
    
    public static void IniciarContagem(int numero) {
        
        if (numero==0){
            System.out.print(0);
        }
        else{
         System.out.println(numero);
         IniciarContagem(numero - 1);
        }
    }

    }

