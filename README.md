# Actividad: División de Pilas en Pares e Impares - Estructura de Datos

Esta actividad fue desarrollada como parte de la asignatura **Laboratorio de Estructura de Datos** (3er Semestre) en la **Universidad Autónoma del Caribe**.

## Descripción de la Actividad

El objetivo principal de este taller es implementar una estructura de datos tipo **Pila** (Stack) utilizando nodos dinámicos. El programa debe cumplir con el siguiente requerimiento:

> "Leer una pila de números y dividirlas en dos pilas, una con los pares y la otra con los impares."

## Arquitectura de la Solución

El código está organizado bajo un enfoque orientado a objetos, utilizando las siguientes clases:

- **`Nodo.java`**: Representa la unidad básica de la pila, conteniendo el valor entero (`dato`) y una referencia al siguiente nodo.
- **`Pila.java`**: Implementa la lógica principal de la estructura de datos:
  - `insertarNodo(int valor)`: Operación Push (apilar).
  - `leerPila()`: Recorre y muestra los elementos actuales por consola.
  - `rellenarPila(int cantidad, int min, int max)`: Método de utilidad para generar datos aleatorios de prueba.
  - `dividirPila()`: Lógica central que filtra los nodos según su valor para crear las pilas resultantes.
- **`Resultado.java`**: Clase auxiliar diseñada para encapsular, gestionar y mostrar las pilas de pares e impares de forma organizada.
- **`TrabajoGrupalCorte2.java`**: Clase principal que ejecuta un escenario de prueba con 10 números aleatorios.

## Requisitos del Sistema

Para poder compilar y ejecutar esta actividad, se requiere lo siguiente:

- **Java Development Kit (JDK):** Versión 8 o superior instalada.
- **Apache Maven:** Configurado en el sistema para la gestión de dependencias y ejecución.
- **IDE (Opcional):** NetBeans (recomendado), IntelliJ IDEA, Eclipse o VS Code con extensiones de Java.

## Ejecución del Taller

Para correr el ejercicio correctamente, es necesario situarse en la carpeta raíz donde se encuentra el archivo `pom.xml`.

### Opción 1: Línea de Comandos (Maven)

Desde una terminal en la raíz del taller:

1.  **Limpiar y Compilar:**
    ```bash
    mvn clean compile
    ```
2.  **Ejecutar la Clase Principal:**
    ```bash
    mvn exec:java -Dexec.mainClass="com.mycompany.trabajogrupalcorte2.TrabajoGrupalCorte2"
    ```

### Opción 2: Uso de IDE (NetBeans)

1.  Abra el proyecto en NetBeans (**File > Open Project**).
2.  En el árbol del proyecto, navegue hasta: `Source Packages > com.mycompany.trabajogrupalcorte2`.
3.  Haga clic derecho sobre **`TrabajoGrupalCorte2.java`**.
4.  Seleccione la opción **Run File** o presione `Shift + F6`.

## Ejemplo de Funcionamiento

Al ejecutar el código, se visualiza la pila original y la posterior separación:

```text
Pila llenada aleatoriamente
| Pila |
| 42 |
| 15 |
| 7 |
...

| Pila PAR |
| 42 |
...

| Pila IMPAR |
| 15 |
| 7 |
...
```

---

_Este taller fue realizado con fines académicos para demostrar el uso y manipulación de estructuras de datos lineales (Corte 2)._
