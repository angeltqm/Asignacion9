/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asignacion9;
import java.io.File;
import java.util.Stack;
/**
 *
 * @author angel
 */
public class Ejercicio3Iterativa {
    //Metodo iterativo
    
    public static void listarIterativo(File raiz){
        Stack<File> stack = new Stack<>();
        Stack<String> indentStack = new Stack<>();
        stack.push(raiz);
        indentStack.push("");
        
        while (!stack.isEmpty()){
            File current = stack.pop();
            String indent = indentStack.pop();
            System.out.println(indent+current.getName());
            
            if(current.isDirectory()){
                File[] archivos = current.listFiles();
                if (archivos !=null){
                    for (int i = archivos.length -1;i>=0;i--){
                        stack.push(archivos[i]);
                        indentStack.push(indent+" ");
                    }
                }
            }
        }
    }
    public static void main(String[] args){
        File raiz = new File("//Ruta//.");
        listarIterativo(raiz);
    }
}
