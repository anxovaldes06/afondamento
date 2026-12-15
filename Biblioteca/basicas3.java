package Biblioteca;

public class basicas3 {

    public static double[] resolverCramer3x3(int[][] coeficientes, int[][] independientes) {
        if (coeficientes == null || coeficientes.length != 3) {
            throw new IllegalArgumentException("Solo se admiten sistemas de 3 ecuaciones.");
        }
        for (int i = 0; i < 3; i++) {
            if (coeficientes[i] == null || coeficientes[i].length != 3) {
                throw new IllegalArgumentException("La matriz de coeficientes debe ser cuadrada (3x3).");
            }
        }
        if (independientes == null || independientes.length != 3 || independientes[0].length != 1) {
            throw new IllegalArgumentException("El vector de términos independientes debe ser de dimensión 3x1.");
        }

        int[][] matrizX = copiarMatriz3x3(coeficientes);
        int[][] matrizY = copiarMatriz3x3(coeficientes);
        int[][] matrizZ = copiarMatriz3x3(coeficientes);

        for (int fila = 0; fila < 3; fila++) {
            matrizX[fila][0] = independientes[fila][0];
            matrizY[fila][1] = independientes[fila][0];
            matrizZ[fila][2] = independientes[fila][0];
        }

        int detSistema = basicas2.determinant3x3(coeficientes);
        int detX = basicas2.determinant3x3(matrizX);
        int detY = basicas2.determinant3x3(matrizY);
        int detZ = basicas2.determinant3x3(matrizZ);

        System.out.println("Determinante del sistema (D) = " + detSistema);
        System.out.println("Determinante de X (Dx)       = " + detX);
        System.out.println("Determinante de Y (Dy)       = " + detY);
        System.out.println("Determinante de Z (Dz)       = " + detZ);

        if (detSistema == 0) {
            throw new IllegalArgumentException("El determinante del sistema es 0; no tiene solución única por Cramer.");
        }

        double x = Math.round(((double) detX / detSistema) * 100.0) / 100.0;
        double y = Math.round(((double) detY / detSistema) * 100.0) / 100.0;
        double z = Math.round(((double) detZ / detSistema) * 100.0) / 100.0;

        return new double[] { x, y, z };
    }

    public static void imprimirTresNumeros(double[] soluciones) {
        if (soluciones == null || soluciones.length != 3) {
            throw new IllegalArgumentException("Se esperaban 3 valores (x, y, z).");
        }
        System.out.println("La solución del sistema es (x,y,z) = (" +
                soluciones[0] + "," + soluciones[1] + "," + soluciones[2] + ")");
    }

    private static int[][] copiarMatriz3x3(int[][] original) {
        int[][] copia = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                copia[i][j] = original[i][j];
            }
        }
        return copia;
    }
}