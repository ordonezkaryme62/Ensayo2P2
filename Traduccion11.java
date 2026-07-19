
package traduccion.pkg11;

import java.util.Scanner;

/**
 *
 * @author [Karyme Nohelya Ordoñez Solano]
 */
public class Traduccion11 {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        int numero;
        int mayor = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            numero = sc.nextInt();

            if (numero > mayor) mayor = numero;
            if (numero < menor) menor = numero;
        }

        System.out.println("\n--- Resultados ---");
        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);

    }
    
}
