
package tareaestructurascontrol;
import java.util.Scanner;
/**
 * @author Airton Jimmy rodriguez bravo
 */
public class ejercicio10 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int numero;
        int suma = 0;
        double promedio;

        for (int i = 1; i <= 10; i++) {

            System.out.print("Ingrese el numero " + i + ": ");
            numero = entrada.nextInt();

            suma = suma + numero;
        }

        promedio = (double) suma / 10;

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);

        entrada.close();
    }
}
