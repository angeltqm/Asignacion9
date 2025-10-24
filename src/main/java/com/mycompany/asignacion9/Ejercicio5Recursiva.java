/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asignacion9;

/**
 *
 * @author angel
 */
public class Ejercicio5Recursiva {
    // Método recursivo
    public static boolean esPalindromoRecursivo(String s) {
        // Caso base
        if (s.length() <= 1) {
            return true;
        }

        // Caso base especial si tiene 2 caracteres iguales
        if (s.length() == 2) {
            return s.charAt(0) == s.charAt(1);
        }

        // Caso recursivo
        if (s.charAt(0) == s.charAt(s.length() - 1)) {
            return esPalindromoRecursivo(s.substring(1, s.length() - 1));
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        int numero = 12321;
        String cadena = Integer.toString(numero);

        System.out.println("Recursivo: " + esPalindromoRecursivo(cadena));
    }
}
