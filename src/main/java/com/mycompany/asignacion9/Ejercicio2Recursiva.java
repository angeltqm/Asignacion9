/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asignacion9;

/**
 *
 * @author angel
 */
public class Ejercicio2Recursiva {
    //Metodo recursivo
    public static int contarRecursivo(int[] arr, int x, int indice){
        //Caso base
        if (indice >= arr.length){
            return 0;
        }
        return (arr[indice] == x ? 1 : 0) + contarRecursivo(arr, x, indice +1);
    }
    
    public static void main(String[] args){
        int[] arreglo = {2,4,2,8,2,3};
        int x = 2;
        
        System.out.println("Recursivo: "+contarRecursivo(arreglo, x, 0));
    }
}
