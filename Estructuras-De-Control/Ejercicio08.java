/**
 * @author Jeremy Efren Correa Armijos
 */
import java.util.Scanner;

public class Ejercicio08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String contrasenaCorrecta = "java2026";
        String ingresada;

        do {
            System.out.print("Ingrese la contraseña: ");
            ingresada = sc.nextLine();
        } while (!ingresada.equals(contrasenaCorrecta));

        System.out.println("Acceso concedido.");

        sc.close();
    }
}
