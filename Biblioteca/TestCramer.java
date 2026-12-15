package Biblioteca;

import java.util.Scanner;

public class TestCramer {
    public static void main(String[] args) {
    

        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== INTRODUCIR POR TECLADO (3x3) ===");
        System.out.println("Introduce la matriz de coeficientes (3x3):");
        int[][] coeficientes = basicas2.fillFromKeyboard(sc, 3, 3);

        System.out.println("Introduce los términos independientes (3x1):");
        int[][] independientes = basicas2.fillFromKeyboard(sc, 3, 1);

        try {
            double[] solucion = basicas3.resolverCramer3x3(coeficientes, independientes);
            basicas3.imprimirTresNumeros(solucion);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}