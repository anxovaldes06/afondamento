package examenAfondamento.EJ1;

import java.util.Scanner;



public class logicaEJ1 {       

                        
     public static int[][] fillFromKeyboard(Scanner sc, int rows, int cols) {   
        int[][] array = new int[rows][cols];        // crea matriz con número de filas y columnas 
        System.out.println("Añade " + (rows * cols) + " números: ");    // mostrar números a introducir ( filas * columnas)
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {       
                System.out.print("Elemento [" + i + "][" + j + "]: ");  
                array[i][j] = sc.nextInt();
            }
        }
        return array;       
    }
     /*recorre filas y columnas y te pide número a introducir en posición de la matriz ,
       por último devuelve matriz rellena  */ 
      

     public static int[][] fillFromKeyboard(int rows, int cols) {
        return fillFromKeyboard(new Scanner(System.in), rows, cols);
    }   //sobrecarga método anterior para que no tengas que pasarle el escáner, solo número de filas y columnas

   
     
    public static int determinante4x4(int[][] matriz) {
        if (matriz.length != 4 || matriz[0].length != 4) {
            throw new IllegalArgumentException("La matriz debe ser estrictamente de dimensiones 4x4");
        }

        // Submatriz M0 (quitando fila 0, columna 0)
        int detM0 = matriz[1][1] * (matriz[2][2] * matriz[3][3] - matriz[2][3] * matriz[3][2])
                  - matriz[1][2] * (matriz[2][1] * matriz[3][3] - matriz[2][3] * matriz[3][1])
                  + matriz[1][3] * (matriz[2][1] * matriz[3][2] - matriz[2][2] * matriz[3][1]);

        // Submatriz M1 (quitando fila 0, columna 1)
        int detM1 = matriz[1][0] * (matriz[2][2] * matriz[3][3] - matriz[2][3] * matriz[3][2])
                  - matriz[1][2] * (matriz[2][0] * matriz[3][3] - matriz[2][3] * matriz[3][0])
                  + matriz[1][3] * (matriz[2][0] * matriz[3][2] - matriz[2][2] * matriz[3][0]);

        // Submatriz M2 (quitando fila 0, columna 2)
        int detM2 = matriz[1][0] * (matriz[2][1] * matriz[3][3] - matriz[2][3] * matriz[3][1])
                  - matriz[1][1] * (matriz[2][0] * matriz[3][3] - matriz[2][3] * matriz[3][0])
                  + matriz[1][3] * (matriz[2][0] * matriz[3][1] - matriz[2][1] * matriz[3][0]);

        // Submatriz M3 (quitando fila 0, columna 3)
        int detM3 = matriz[1][0] * (matriz[2][1] * matriz[3][2] - matriz[2][2] * matriz[3][1])
                  - matriz[1][1] * (matriz[2][0] * matriz[3][2] - matriz[2][2] * matriz[3][0])
                  + matriz[1][2] * (matriz[2][0] * matriz[3][1] - matriz[2][1] * matriz[3][0]);

        // Multiplicamos el elemento de la fila 0 por su determinante y seguimos estructura (detA - detB + detC - detD)
        return matriz[0][0] * detM0
             - matriz[0][1] * detM1
             + matriz[0][2] * detM2
             - matriz[0][3] * detM3;
    }

     

    public static int pedirYCalcularDeterminante4x4(Scanner sc) {
        System.out.println("--- Introduce una matriz 4x4 para calcular su determinante ---");
        int[][] matriz4x4 = fillFromKeyboard(sc, 4, 4); //introducimos matriz 4 * 4
        
        System.out.println("\nMatriz introducida:");
        printArray(matriz4x4);     //mostramos matriz (array)

        int resultado = determinante4x4(matriz4x4); 
        System.out.println("El determinante es: " + resultado);
        
        return resultado;       
        /*llamamos método determinante4x4 y calculamos el determinante de la matriz pasada, 
        devolvemos resultado */
    }

      public static int pedirYCalcularDeterminante4x4() {
        Scanner sc = new Scanner(System.in);          
        return pedirYCalcularDeterminante4x4(sc);
          //como ocurría con fillFromKeyboard, este método sobrecarga el anterior para no tener que pasar escáner
    }           


    public static void printArray(int[][] array) {
        for (int[] row : array) {
            for (int element : row) {
                System.out.print(element + " ");
            }
            System.out.println();       //método para imprimir elementos de la matriz recorriendo el array
        }
    }

}
