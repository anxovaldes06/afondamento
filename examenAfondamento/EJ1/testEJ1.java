package examenAfondamento.EJ1;

public class testEJ1 {
    public static void main(String[] args) {
        System.out.println("=== INICIO DEL TEST DE DETERMINANTE ===");
        
        try {
            logicaEJ1.pedirYCalcularDeterminante4x4();
                            //llamamos al método en clase logicaEJ1 para pedir y calcular determinante 4 * 4
        } catch (Exception e) {
            System.out.println("Error durante la ejecución del test: " + e.getMessage());
        }   //Atrapamos e imprimimos si ocurre un error en la ejecución
        
        System.out.println("=== FIN DEL TEST ===");
    }
}