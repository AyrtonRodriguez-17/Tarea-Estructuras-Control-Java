package tareaestructurascontrol;

import java.util.Scanner;

/**
 * @author Airton Jimmy rodriguez bravo
 */
public class ejercicio7 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int numero;
        int suma = 0;
        int cantidad = 0;

        System.out.print("Ingrese un numero positivo (negativo para terminar): ");
        numero = entrada.nextInt();

        while (numero >= 0) {

            suma = suma + numero;
            cantidad++;

            System.out.print("Ingrese otro numero (negativo para terminar): ");
            numero = entrada.nextInt();
        }

        System.out.println("--- RESULTADOS ---");
        System.out.println("Cantidad de numeros ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);

        entrada.close();
    }
}
