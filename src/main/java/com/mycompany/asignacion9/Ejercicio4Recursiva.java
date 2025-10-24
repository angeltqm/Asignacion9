/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asignacion9;

/**
 *
 * @author angel
 */
public class Ejercicio4Recursiva {
    //Metodo recursivo
    public static String invertirRecursivo(String cadena){
        //Caso base
        if (cadena.length()<=1){
            return cadena;
        }
        //Caso recursivo
        return cadena.charAt(cadena.length()-1)
                + invertirRecursivo(cadena.substring(0, cadena.length()-1));
    }
    public static void main(String[] args){
        String texto = "hola";
        System.out.println("Recursiva: "+invertirRecursivo(texto));
    }
}
