/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.ex04;

// O import do Arrays não era necessário, então foi removido.
import java.util.Scanner;

/**
 *
 * @author Luquinhas
 */
public class Ex04 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Pede a palavra/frase e LÊ a entrada do usuário CORRETAMENTE.
        System.out.print("Digite uma palavra ou frase: ");
        String s = sc.nextLine();

        // 2. Pede a letra a ser contada e LÊ a entrada.
        System.out.print("Digite a letra que você deseja contar: ");
        // Lemos a próxima linha e pegamos apenas o primeiro caractere.
        char letra = sc.nextLine().charAt(0);

        // 3. CHAMA a função e GUARDA o resultado em uma variável.
        int resultado = contar(s, letra);

        // 4. EXIBE o resultado final de forma clara.
        System.out.println("A letra '" + letra + "' aparece " + resultado + " vez(es) em \"" + s + "\".");
        
        sc.close(); // É uma boa prática fechar o Scanner no final.
    }

    
    public static int contar(String s, char letra) {
        // CASO BASE: Se a string estiver vazia, não há letras para contar.
        // s.isEmpty() é uma forma mais moderna de escrever s.length() == 0.
        if (s.isEmpty()) {
            return 0;
        }
        
        // PASSO RECURSIVO:
        // 1. Verifica o primeiro caractere da string.
        // Se for igual à letra, 'cont' vale 1, senão, vale 0.
        int cont = (s.charAt(0) == letra) ? 1 : 0;
        
        // 2. Retorna a contagem atual (0 ou 1) somada ao resultado da
        // chamada recursiva para o RESTANTE da string (s.substring(1)).
        return cont + contar(s.substring(1), letra);
    }
}