/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.colas;

/**
 *
 * @author danie
 */
public class nodoColas {
    private int dato;          // valor almacenado en el nodo
    private nodoColas siguiente;     // referencia al siguiente nodo (null si es el último)

    // Constructores
    public nodoColas(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
    
    public nodoColas(int x, nodoColas sig){
        this.dato = x;
        this.siguiente = sig;
    }
    
    // Getters y Setters
    public void setDato(int x){
        this.dato = x;
    }
    
    public int getDato(){
        return dato;
    }
    
    public void setSiguiente(nodoColas sig){
        this.siguiente = sig;
    }
    
    public nodoColas getSiguiente(){
        return siguiente;
    }
}
