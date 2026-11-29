
package tareaestructurascontrol;
import java.util.Scanner;

/**
 * @author Airton Jimmy rodriguez bravo
 */
public class ejercicio9 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int numero;

        System.out.print("Ingrese un numero entero: ");
        numero = entrada.nextInt();

        System.out.println("\n--- TABLA DE MULTIPLICAR ---");

        for (int i = 1; i <= 12; i++) {

            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        entrada.close();
    }
}
