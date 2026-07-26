public class Ejercicio7 {

    static boolean esMayorDeEdad(int edad) {
        return edad >= 18;
    }

    static void saludar() {
        System.out.println("¡Bienvenido al programa!");
    }

    public static void main(String[] args) {
        saludar();
        System.out.println(esMayorDeEdad(15));
        System.out.println(esMayorDeEdad(20));
    }
}
