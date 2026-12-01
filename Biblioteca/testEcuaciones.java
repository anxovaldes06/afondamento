package Biblioteca;

import java.util.Scanner;

public class testEcuaciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("dame un array 2x2 : A matriz de coeficientes");
        int[][] coeficientes = basicas2.fillFromKeyboard(sc, 2, 2);
        basicas2.print2DArray(coeficientes);

        System.out.println("dame una array de constantes b: 2 filas x 1 col:");
        int[][] independientes = basicas2.fillFromKeyboard(sc, 2, 1);

        basicas2.print2DArray(independientes);

        System.out.println(" la matriz incógnita es... X= A^-1 * b");

        double incognita[] = basicas2.solveLinearSystem(coeficientes, independientes);
        basicas2.print2DArrayDouble(incognita);
    }
}