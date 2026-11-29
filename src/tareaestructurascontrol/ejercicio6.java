
package tareaestructurascontrol;
import java.util.Scanner;

/**
 * @author Airton Jimmy rodriguez bravo
 */
public class ejercicio6 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int numero;

        System.out.print("Ingrese un numero del 1 al 7: ");
        numero = entrada.nextInt();

        switch (numero) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miercoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sabado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Numero invalido. Ingrese un valor del 1 al 7.");
        }

        entrada.close();
    }
}
