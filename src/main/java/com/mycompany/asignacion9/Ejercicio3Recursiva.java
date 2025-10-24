/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.asignacion9;

import java.io.File;

/**
 *
 * @author angel
 */
public class Ejercicio3Recursiva {
    //Metodo recursivo
    public static void listar(File carpeta, String indent){
        //Caso base
        if (!carpeta.exists()){
            System.out.println("La carpeta no existe");
            return;
        }
        
        //Caso recursivo
        if (carpeta.isFile()){
            System.out.println(indent+"- "+carpeta.getName());
        }else if(carpeta.isDirectory()){
            System.out.println(indent+"+ "+carpeta.getName());
            File[] elementos = carpeta.listFiles();
            if (elementos != null){
                for (File elemento : elementos){
                    listar(elemento, indent + " ");
                }
            }
        }
    }
    public static void main(String[] args){
        File raiz = new File("//Ruta del directorio//");
        listar(raiz,"");
    }
}
