/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajogrupalcorte2;

/**
 * Clase encargada de almacenar y mostrar los resultados del proceso de división de la pila.
 * Actúa como un contenedor para las pilas resultantes de números pares e impares.
 * 
 * @author Julian
 */
public class Resultado {
    /** Referencia a la pila que contiene únicamente números pares */
    public Pila par;
    /** Referencia a la pila que contiene únicamente números impares */
    public Pila impar;

    /**
     * Constructor que inicializa los contenedores de pilas en nulo.
     */
    public Resultado() {
        this.par = null;
        this.impar = null;
    }
    
    /**
     * Imprime en consola el contenido de ambas pilas (par e impar) de forma estructurada.
     * Si una pila está vacía, muestra un mensaje informativo.
     */
    public void imprimirResultado() {
        if (par.estaVacia()) {
            System.out.println("No hay elementos en la lista par");
        } else {
            Nodo actualPar = par.cabeza;
            System.out.println("| Pila PAR |");
            while (actualPar != null) {                
                System.out.println("| " + actualPar.dato + " |");
                actualPar = actualPar.siguiente;
            }
        }
        
        if (impar.estaVacia()) {
            System.out.println("No hay elementos en la lista impar");            
        } else {
            Nodo actualImpar = impar.cabeza;
            System.out.println("| Pila IMPAR |");
            while (actualImpar != null) {                
                System.out.println("| " + actualImpar.dato + " |");
                actualImpar = actualImpar.siguiente;
            }
        }
    }
}
