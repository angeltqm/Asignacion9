/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asignacion9;

/**
 *
 * @author angel
 */
public class Ejercicio5Iterativa {
    //Metodo iterativo
    public static boolean esPalindromoIterativo(int num) {
        String s = Integer.toString(num);
        int i = 0;
        int j = s.length() - 1;

        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        int numero = 12321;
        System.out.println("Iterativo: " + esPalindromoIterativo(numero));
    }
}
