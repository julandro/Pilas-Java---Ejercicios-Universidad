/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.trabajogrupalcorte2;

/**
 * Clase principal que actúa como punto de entrada del programa.
 * Coordina la creación de la pila, su llenado aleatorio y la ejecución de la división.
 * 
 * @author Julian
 */
public class TrabajoGrupalCorte2 {

    /**
     * Método principal (Main) que inicia el taller de Estructura de Datos.
     * @param args Argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        Pila pila = new Pila();
        
        // Se llena la pila inicial con 10 valores entre 1 y 100
        pila.rellenarPila(10, 1, 100);
        
        // Se ejecuta la lógica de división y se muestran resultados
        pila.dividirPila();
    }
}
