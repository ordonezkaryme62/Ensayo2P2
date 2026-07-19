
package traduccion7;

import java.util.Scanner;

/**
 *
 * @author [Karyme Nohelya Ordoñez Solano]
 */
public class Traduccion7 {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        int numero;
        int cantidad = 0;
        int suma = 0;

        System.out.println("Ingrese números positivos. Escriba un número negativo para terminar.");

        do {
            System.out.print("Número: ");
            numero = sc.nextInt();

            if (numero >= 0) {
                suma += numero;
                cantidad++;
            }
        } while (numero >= 0);

        System.out.println("\n--- Resultados ---");
        System.out.println("Cantidad de números ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);
    }
    
}
