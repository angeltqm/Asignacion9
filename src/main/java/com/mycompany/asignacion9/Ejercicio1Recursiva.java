/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asignacion9;

/**
 *
 * @author angel
 */
public class Ejercicio1Recursiva {
//Modo recursivo

    public static int sumaRecursiva(int[] arr, int n) {
        //Caso base
        if (n <= 0) {
            return 0;
        }
        //Caso recursivo
        return arr[n - 1] + sumaRecursiva(arr, n - 1);
    }

    public static void main(String[] args) {
        int[] arreglo = {4, 2, 7, 1};
        System.out.print("Suma recursiva " + sumaRecursiva(arreglo, arreglo.length));
    }

}