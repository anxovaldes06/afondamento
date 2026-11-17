package Biblioteca;



public class testAdjunta {

public static void main(String[] args) {
    
System.out.println("dame un array 3x3");
int[][] matriz = basicas.fillFromKeyboard(3, 3);

basicas.printArray(matriz);

System.out.println("La adjunta de la matriz es:");

int[][] adjunta = basicas.calcularAdjuntaTranspuesta3x3(matriz);

basicas.printArray(adjunta);

System.out.println(" y la inversa es..." );

double[][] inversa = basicas.calcularInversa3x3(matriz);

basicas.printArrayDecimal(inversa);

System.out.println("comprobacion de la inversa multiplicando la matriz por su inversa, debe dar la identidad");

double[][] identidad = basicas.calcularIdentidad(matriz, inversa);

basicas.printArrayDecimal(identidad);


}
}