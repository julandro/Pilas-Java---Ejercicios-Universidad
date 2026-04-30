/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajogrupalcorte2;

import java.util.Random;

/**
 *
 * @author julan
 */
public class Pila {
    public Nodo cabeza;
    public int size;

    public Pila() {
        this.cabeza = null;
    }
    
    public boolean estaVacia() {
        return cabeza == null;
    }
    
    public void insertarNodo(int valor) {
        Nodo nuevoNodo = new Nodo();
        
        nuevoNodo.dato = valor;
        
        nuevoNodo.siguiente = cabeza;
        cabeza = nuevoNodo;
        
        size += 1;
    }
    
    public void leerPila() {
        if (estaVacia()) {
            System.out.println("La Pila está vacia");
            return;
        }

        Nodo actual = cabeza;
        
        System.out.println("| Pila |");
        while (actual != null) {            
            System.out.println("| " + actual.dato + " |");

            actual = actual.siguiente;
        }
    }
    
        
    public void rellenarPila(int cantidadValores, int min, int max) {
        Random random = new Random();
        
        for (int i = 0; i < cantidadValores+1; i++) {
            int valorRandom = random.nextInt(min, max+1);
            insertarNodo(valorRandom);
        }
        
        System.out.println("Pila llenada aleatoriamente");
        leerPila();
    }
    
    public Resultado dividirPila() {
        Resultado resultado = new Resultado();

        if (estaVacia()) {
            System.out.println("La Pila está vacia");
            return resultado;
        }

        Pila pilaPares = new Pila();
        Pila pilaImpares = new Pila();
        Nodo actual = cabeza;
        
        while (actual != null) {            
            if (actual.dato % 2 == 0) {
                pilaPares.insertarNodo(actual.dato);
            } else {
                pilaImpares.insertarNodo(actual.dato);
            }
            actual = actual.siguiente;
        }
        resultado.par = pilaPares;
        resultado.impar = pilaImpares;
        
        resultado.imprimirResultado();
        
        return resultado;
    }
    
}
