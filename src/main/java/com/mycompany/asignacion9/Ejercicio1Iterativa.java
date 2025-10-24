/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asignacion9;

/**
 *
 * @author angel
 */
public class Ejercicio1Iterativa {
    //Modo iterativo
    public static int sumaIterativa(int[] arr){
        int suma = 0;
        for (int i = 0; i < arr.length; i++){
            suma +=arr[i];
        }
        return suma;
    }
    
    public static void main (String[] args){
        int[] arreglo = {4,2,7,1};
        System.out.println("Suma iterativa: "+sumaIterativa(arreglo));
    }
}
