public class Ejercicio2 {

    public static void main(String[] args) {

        int a = 15;
        int b = 4;

        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));
        System.out.println("División entera: " + (a / b));
        System.out.println("Residuo: " + (a % b));
        // Reto extra: ¿por qué 15 / 4 no da 3.75? Piensen en el tipo de dato que usaron.//
        // Porque a y b son de tipo int, para obtener los decimales debemos ocupar tipo double//
    }
}
