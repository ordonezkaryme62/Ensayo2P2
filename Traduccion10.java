
package traduccion10;

import java.util.Scanner;

/**
 *
 * @author [Karyme Nohelya Ordoñez Solano]
 */
public class Traduccion10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int suma = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            int numero = sc.nextInt();
            suma += numero;
        }

        double promedio = suma / 10.0;

        System.out.println("\n--- Resultados ---");
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);
    }
    
}
