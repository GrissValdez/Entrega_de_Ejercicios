import java.util.Scanner;
public class Ejercicio3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese el precio del producto: $ ");
        double precio = sc.nextDouble();

        System.out.println(nombre + ", el producto cuesta $" + precio);

    }
}
