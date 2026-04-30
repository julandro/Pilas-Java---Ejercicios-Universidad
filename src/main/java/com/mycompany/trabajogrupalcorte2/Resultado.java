/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajogrupalcorte2;

/**
 *
 * @author julan
 */
public class Resultado {
    public Pila par;
    public Pila impar;

    public Resultado() {
        this.par = null;
        this.impar = null;
    }
    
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
