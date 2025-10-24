/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asignacion9;

/**
 *
 * @author angel
 */
public class Ejercicio2Iterativa {
    //Metodo iterativo
    public static int contarIterativo(int[] arr, int x){
        int contador = 0;
        for(int i = 0; i<arr.length; i++){
            if (arr[i] == x){
                contador++;
            }
        }
        return contador;
    }
     public static void main(String[] args){
         int[] arreglo = {2,4,2,8,2,3};
         int x = 2;
         
         System.out.println("Iterativo: "+contarIterativo(arreglo, x));
     }
}
