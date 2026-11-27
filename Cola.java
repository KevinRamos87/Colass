/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.colas;

/**
 *
 * @author danie
 */
public class Cola {
    private nodoColas frente;
    private nodoColas final_;
    private int tamano = 0;

    private void estaVacia() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }
    }

    public void enqueue(int valor) {
        nodoColas nuevo = new nodoColas(valor);
        if (isEmpty()) {
            frente = nuevo;               // primer elemento: es a la vez frente y final
        } else {
            final_.setSiguiente(nuevo);   // se engancha después del último actual
        }
        final_ = nuevo;
        tamano++;
    }

    public int dequeue() {
        estaVacia();
        int valor = frente.getDato();
        frente = frente.getSiguiente();   // el segundo elemento pasa a ser el nuevo frente
        if (frente == null) {
            final_ = null;                // la cola quedó vacía: también se limpia el final
        }
        tamano--;
        return valor;
    }

    public int peek() {
        estaVacia();
        return frente.getDato();
    }

    public boolean isEmpty() {
        return frente == null;
    }

    public int size() {
        return tamano;
    }
}