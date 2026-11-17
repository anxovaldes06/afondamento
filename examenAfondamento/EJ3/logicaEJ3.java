package examenAfondamento.EJ3;

import java.util.Scanner;

public class logicaEJ3 {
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

    // Devuelve la traspuesta de una matriz
    public static int[][] transpose(int[][] array) {

        int rows = array.length;
        int cols = array[0].length;

        int[][] transposed = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                transposed[j][i] = array[i][j];
                // invierte el orden de las columnas y filas
            }
        }

        return transposed;
    }
    //Método booleano para comprobar si matriz es simétrica
    public static boolean esSimetrica(int[][] array) {
        int rows = array.length;
        int cols = array[0].length;

        if (rows != cols) {
            throw new IllegalArgumentException("la matriz debe ser cuadrada para ser simétrica");
        }   // número de columnas y filas deben ser iguales

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (array[i][j] != array[j][i]) {
                    return false;
                }
            }
        }
        return true;
        //si al trasponer (intercambias las filas y columnas ) la matriz sigue igual devuelve true , si no false
    }

     // Calcula la traza de una matriz cuadrada
    public static int calcularTraza(int[][] matriz) {

        int traza = 0;

        for (int i = 0; i < matriz.length; i++) {

            traza += matriz[i][i];
            // la traza de una matriz cuadrada es la suma de elementos en la diagonal principal, 
            // si matriz es tamaño 2*2 suma los elementos en posiciones (0,0) y (1,1)
        }

        return traza;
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
