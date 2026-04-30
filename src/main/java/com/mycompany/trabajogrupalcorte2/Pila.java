/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajogrupalcorte2;

import java.util.Random;

/**
 * Implementación de una estructura de datos tipo Pila (LIFO) utilizando nodos.
 * Incluye métodos para la manipulación de datos y la lógica de separación de pares e impares.
 * 
 * @author Julian
 */
public class Pila {
    /** Nodo que representa el tope de la pila */
    public Nodo cabeza;
    /** Cantidad de elementos actualmente en la pila */
    public int size;

    /**
     * Constructor por defecto que inicializa una pila vacía.
     */
    public Pila() {
        this.cabeza = null;
    }
    
    /**
     * Verifica si la pila no contiene elementos.
     * @return true si la pila está vacía, false en caso contrario.
     */
    public boolean estaVacia() {
        return cabeza == null;
    }
    
    /**
     * Inserta un nuevo elemento en el tope de la pila (operación Push).
     * @param valor El número entero a ser almacenado.
     */
    public void insertarNodo(int valor) {
        Nodo nuevoNodo = new Nodo();
        nuevoNodo.dato = valor;
        nuevoNodo.siguiente = cabeza;
        cabeza = nuevoNodo;
        size += 1;
    }
    
    /**
     * Recorre la pila de principio a fin y muestra sus elementos en consola.
     */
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
    
    /**
     * Llena la pila con una cantidad determinada de valores aleatorios.
     * @param cantidadValores Número de elementos a generar.
     * @param min Valor mínimo posible.
     * @param max Valor máximo posible.
     */
    public void rellenarPila(int cantidadValores, int min, int max) {
        Random random = new Random();
        for (int i = 0; i < cantidadValores+1; i++) {
            int valorRandom = random.nextInt(min, max+1);
            insertarNodo(valorRandom);
        }
        System.out.println("Pila llenada aleatoriamente");
        leerPila();
    }
    
    /**
     * Divide la pila actual en dos nuevas pilas basándose en si los números son pares o impares.
     * Utiliza el operador residuo (%) para determinar la paridad de cada dato.
     * 
     * @return Un objeto de tipo Resultado que contiene las pilas de pares e impares.
     */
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
            // Lógica de separación: residuo 0 indica número par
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
