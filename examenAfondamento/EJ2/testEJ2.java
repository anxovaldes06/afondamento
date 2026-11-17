package examenAfondamento.EJ2;


public class testEJ2 {

    public static void main(String[] args) {

        System.out.println("=== INICIO TEST EJERCICIO 2 ===");

        try {

            logicaEJ2.comprobarPropiedadAsociativa();
            //llamamos al método en clase logicaEJ2 para comprobar propiedad asociativa


        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
            //Atrapamos e imprimimos si ocurre un error en la ejecución
        }

        System.out.println("=== FIN TEST EJERCICIO 2 ===");
    }
}