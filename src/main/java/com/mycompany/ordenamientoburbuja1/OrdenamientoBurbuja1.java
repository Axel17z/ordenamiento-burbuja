package com.mycompany.ordenamientoburbuja1;

public class OrdenamientoBurbuja1 {

    public static void main(String[] args) {
        // Declaramos el arreglo con números desordenados
        int[] arreglo = {5, 3, 8, 4};

        // Mostramos el arreglo original antes de ordenar
        System.out.println("Arreglo original:");
        imprimirArreglo(arreglo);

        // Llamamos al método que ordena el arreglo usando burbuja
        ordenarBurbuja(arreglo);

        // Mostramos el arreglo ya ordenado
        System.out.println("Arreglo ordenado:");
        imprimirArreglo(arreglo);
    }

    // Método que ordena el arreglo con el algoritmo burbuja y muestra cada paso
    public static void ordenarBurbuja(int[] arr) {
        int n = arr.length;  // Guardamos la longitud del arreglo

        // Ciclo externo: repetimos el proceso n-1 veces
        for (int i = 0; i < n - 1; i++) {
            System.out.println("\nPasada " + (i + 1) + ":");

            // Ciclo interno: recorremos los elementos hasta el último sin ordenar
            for (int j = 0; j < n - 1 - i; j++) {
                System.out.print("  Comparando " + arr[j] + " y " + arr[j + 1]);

                // Si el elemento actual es mayor que el siguiente, intercambiamos
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];     // Guardamos temporalmente el valor actual
                    arr[j] = arr[j + 1];   // Ponemos el valor siguiente en la posición actual
                    arr[j + 1] = temp;     // Ponemos el valor guardado en la posición siguiente

                    System.out.println(" -> se intercambian");
                } else {
                    System.out.println(" -> no se intercambian");
                }

                // Mostramos cómo queda el arreglo después de esta comparación
                System.out.print("  Arreglo ahora: ");
                imprimirArreglo(arr);
            }
        }
    }

    // Método que imprime todos los elementos del arreglo en una línea
    public static void imprimirArreglo(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");  // Imprime cada número seguido de un espacio
        }
        System.out.println();  // Salto de línea después de imprimir el arreglo
    }
}
