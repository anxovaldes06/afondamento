package examenAfondamento.EJ2;

import java.util.Scanner;

public class logicaEJ2 {

    public static int[][] fillFromKeyboard(Scanner sc, int rows, int cols) {
        int[][] array = new int[rows][cols]; // crea matriz con número de filas y columnas
        System.out.println("Añade " + (rows * cols) + " números: "); // mostrar números a introducir ( filas * columnas)
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                array[i][j] = sc.nextInt();
            }
        }
        return array;
    }
    /*
     * recorre filas y columnas y te pide número a introducir en posición de la
     * matriz ,por último devuelve matriz rellena
     */

    public static int[][] fillFromKeyboard(int rows, int cols) {
        return fillFromKeyboard(new Scanner(System.in), rows, cols);
    } // sobrecarga método anterior para que no tengas que pasarle el escáner, solo
      // número de filas y columnas

    // Comprobar multiplicación matriz A y B
    public static int[][] multiplicarMatrices(int[][] A, int[][] B) {

        if (A[0].length != B.length) {
            throw new IllegalArgumentException(
                    "No se pueden multiplicar las matrices");
        } // Comprueba que se puedan multiplicar ( columnas matriz A = filas matriz B)

        int[][] resultado = new int[A.length][B[0].length];
        // la matriz resultado tendrá el número de filas de A y columnas de B
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < B[0].length; j++) {
                for (int k = 0; k < A[0].length; k++) {

                    resultado[i][j] += A[i][k] * B[k][j];
                    // rellena elementos de matriz resultado recorriendo columnas y filas y
                    // devolviendo su multiplicación
                }
            }
        }

        return resultado;
        // devuelve matriz resultado
    }

    // Comprueba si dos matrices son iguales
    public static boolean matricesIguales(int[][] A, int[][] B) {

        if (A.length != B.length || A[0].length != B[0].length) {
            return false;
        }
        // el número de columnas y filas en ambas matrices deben ser iguales

        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[0].length; j++) {

                if (A[i][j] != B[i][j]) {
                    return false;
                }
                // si un elemento en una fila y columna en A no coincide con un elemento de la
                // misma fila y columna en B no son IGUALES
            }
        }

        return true;
    }

    // Pide las matrices y comprueba la propiedad asociativa
    public static void comprobarPropiedadAsociativa() {

        Scanner sc = new Scanner(System.in);

        // le pasamos un número que será el tamaño de la matriz ( n = 2, matriz = 2*2)

        System.out.println("Tamaño de las matrices cuadradas:");
        int n = sc.nextInt();

        // pedimos los elementos de 3 matrices

        System.out.println("\nMATRIZ A");
        int[][] A = fillFromKeyboard(sc, n, n);

        System.out.println("\nMATRIZ B");
        int[][] B = fillFromKeyboard(sc, n, n);

        System.out.println("\nMATRIZ C");
        int[][] C = fillFromKeyboard(sc, n, n);

        int[][] izquierda = multiplicarMatrices(
                multiplicarMatrices(A, B),
                C);

        int[][] derecha = multiplicarMatrices(
                A,
                multiplicarMatrices(B, C));

        System.out.println("\n(A x B) x C");
        printArray(izquierda);

        System.out.println("\nA x (B x C)");
        printArray(derecha);
            
        if (matricesIguales(izquierda, derecha)) {
            System.out.println("\nSe cumple la propiedad asociativa");
        } else {
            System.out.println("\nNo se cumple la propiedad asociativa");
        }
    }

    public static void printArray(int[][] array) {
        for (int[] row : array) {
            for (int element : row) {
                System.out.print(element + " ");
            }
            System.out.println(); // método para imprimir elementos de la matriz recorriendo el array
        }
    }

}