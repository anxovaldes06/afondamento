package Biblioteca;

import java.util.Scanner;

public class basicas2 {

    public static int[][] fillFromKeyboard(int rows, int cols) {
        return fillFromKeyboard(new Scanner(System.in), rows, cols);
    }

    public static int[][] fillFromKeyboard(Scanner sc, int rows, int cols) {
        int[][] array = new int[rows][cols];
        System.out.println("Añade " + (rows * cols) + " números enteros: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]:");
                array[i][j] = sc.nextInt();
            }
        }
        return array;
    }

    public static void print2DArray(int[][] matriz) {
        for (int[] row : matriz) {
            System.out.print("| ");
            for (int elem : row) {
                System.out.print(elem + " ");
            }
            System.out.println("|");
        }
    }

    public static void print2DArrayDouble(double[][] matriz) {
        for (double[] row : matriz) {
            System.out.print("| ");
            for (double elem : row) {
                System.out.printf("%.2f ", elem);
            }
            System.out.println("|");
        }
    }

    public static void print2DArrayDouble(double[] array) {
        for (double value : array) {
            System.out.printf("%.4f ", value);
        }
        System.out.println();
    }

    public static int determinant2x2(int[][] m) {
        return m[0][0] * m[1][1] - m[0][1] * m[1][0];
    }

    public static double[][] inverse2x2(int[][] m) {
        int det = determinant2x2(m);
        double[][] inv = new double[2][2];

        if (det == 0) {
            throw new IllegalArgumentException("La matriz no tiene inversa (determinante = 0).");
        }

        inv[0][0] = (double)  m[1][1] / det;
        inv[0][1] = (double) -m[0][1] / det;
        inv[1][0] = (double) -m[1][0] / det;
        inv[1][1] = (double)  m[0][0] / det;
        return inv;
    }

    public static double[] solveLinearSystem(int[][] coeficientes, int[][] independientes) {
        int n = coeficientes.length;
        if (coeficientes[0].length != n) {
            throw new IllegalArgumentException("La matriz de coeficientes debe ser cuadrada");
        }
        if (independientes.length != n || independientes[0].length != 1) {
            throw new IllegalArgumentException("La matriz de constantes debe ser de dimension " + n + "x1");
        }

        double[][] inv;
        if (n == 2) {
            inv = inverse2x2(coeficientes);
        } else if (n == 3) {
            inv = inverse(coeficientes);
        } else {
            throw new IllegalArgumentException("Solo se soportan sistemas 2x2 o 3x3");
        }

        double[] solucion = new double[n];
        for (int i = 0; i < n; i++) {
            double suma = 0.0;
            for (int j = 0; j < n; j++) {
                suma += inv[i][j] * independientes[j][0];
            }
            solucion[i] = suma;
        }

        return solucion;
    }

    public static int determinant3x3(int[][] m) {
        int a = m[0][0], b = m[0][1], c = m[0][2];
        int d = m[1][0], e = m[1][1], f = m[1][2];
        int g = m[2][0], h = m[2][1], k = m[2][2];

        int pos = a * e * k + b * f * g + c * d * h;
        int neg = c * e * g + a * f * h + b * d * k;
        return pos - neg;
    }

    public static int[][] adjointAndTranspose(int[][] m) {
        int[][] cofactores = new int[3][3];

        cofactores[0][0] =  (m[1][1] * m[2][2] - m[1][2] * m[2][1]);
        cofactores[0][1] = -(m[1][0] * m[2][2] - m[1][2] * m[2][0]);
        cofactores[0][2] =  (m[1][0] * m[2][1] - m[1][1] * m[2][0]);

        cofactores[1][0] = -(m[0][1] * m[2][2] - m[0][2] * m[2][1]);
        cofactores[1][1] =  (m[0][0] * m[2][2] - m[0][2] * m[2][0]);
        cofactores[1][2] = -(m[0][0] * m[2][1] - m[0][1] * m[2][0]);

        cofactores[2][0] =  (m[0][1] * m[1][2] - m[0][2] * m[1][1]);
        cofactores[2][1] = -(m[0][0] * m[1][2] - m[0][2] * m[1][0]);
        cofactores[2][2] =  (m[0][0] * m[1][1] - m[0][1] * m[1][0]);

        int[][] adjTraspuesta = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                adjTraspuesta[j][i] = cofactores[i][j];
            }
        }
        return adjTraspuesta;
    }

    public static double[][] inverse(int[][] m) {
        int det = determinant3x3(m);
        double[][] inv = new double[3][3];

        if (det == 0) {
            System.out.println("La matriz no tiene inversa (determinante = 0).");
            return inv;
        }

        int[][] adjT = adjointAndTranspose(m);
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                inv[i][j] = (double) adjT[i][j] / det;
            }
        }
        return inv;
    }

    public static double[][] multiplyIntDoubles(int[][] a, double[][] b) {
        double[][] res = new double[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                double suma = 0.0;
                for (int k = 0; k < 3; k++) {
                    suma += a[i][k] * b[k][j];
                }
                if (Math.abs(suma) < 1e-9) {
                    suma = 0.0;
                }
                res[i][j] = suma;
            }
        }
        return res;
    }
}