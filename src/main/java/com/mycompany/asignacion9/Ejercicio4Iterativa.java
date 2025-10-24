/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asignacion9;

/**
 *
 * @author angel
 */
public class Ejercicio4Iterativa {
    public static String invertirIterativo(String cadena){
        String invertida = "";
        for (int i = cadena.length() -1; i>= 0;i--){
            invertida += cadena.charAt(i);
        }
        return invertida;
    }
    public static void main(String[] args){
        String texto = "Hola";
        System.err.println("Iterativa: "+invertirIterativo(texto));
    }
}
