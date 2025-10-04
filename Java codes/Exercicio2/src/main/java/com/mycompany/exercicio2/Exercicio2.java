/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicio2;
import java.util.Scanner;
/**
 *
 * @author Luquinhas
 */
public class Exercicio2 {

    public static void main(String[] args) {
        
        Scanner sc  = new Scanner(System.in);
        
        System.out.println("escreva um numero para somar seus digitos: ");
        
        int n = sc.nextInt();
        
        int resultado = soma(n);
   
        System.out.println("A soma dos dígitos de " + n + " é: " + resultado);
        
        sc.close();
    }
        
 public static int soma(int n){
     if (n<10){
         return n;
     }
     else {
         return (n % 10) + soma(n/10);
     }
     
 }      
        
        
    }

