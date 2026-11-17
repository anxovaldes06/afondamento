package examenAfondamento.EJ3;


public class testEJ3 {

    public static void main(String[] args) {


        System.out.println("=== INICIO TEST EJERCICIO 3 ===");

        int[][] matriz = logicaEJ3.fillFromKeyboard( 3, 3);
                //matriz tendrá tamaño 3 * 3
        System.out.println("\nMatriz introducida:");
        logicaEJ3.printArray(matriz);
                //introducimos elementos matriz

        System.out.println("\nMatriz traspuesta:");
        logicaEJ3.printArray(
                logicaEJ3.transpose(matriz));
                //matriz transpuesta

        System.out.println("\n¿Es simétrica? "
                + logicaEJ3.esSimetrica(matriz));
                //devuelve si es simétrica (true/false)

        System.out.println("\nTraza: "
                + logicaEJ3.calcularTraza(matriz));
                //traza
        System.out.println("\n=== FIN TEST EJERCICIO 3 ===");
    }
}