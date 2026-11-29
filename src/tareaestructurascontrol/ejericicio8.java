
package tareaestructurascontrol;
import java.util.Scanner;

/**
 * @author Airton Jimmy rodriguez bravo
 */
public class ejericicio8 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String contraseña;

        System.out.print("Ingrese la contraseña: ");
        contraseña = entrada.nextLine();

        while (!contraseña.equals("java2026")) {

            System.out.println("Contrasenia incorrecta.");

            System.out.print("Intente nuevamente: ");
            contraseña = entrada.nextLine();
        }

        System.out.println("Acceso concedido.");

        entrada.close();
    }
}
