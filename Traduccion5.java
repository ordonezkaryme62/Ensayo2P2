
package traduccion5;

import java.util.Scanner;

/**
 *
 * @author [Karyme Nohelya Ordoñez Solano]
 */
public class Traduccion5 {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una calificación entre 0 y 10: ");
        double calificacion = sc.nextDouble();

        if (calificacion >= 9 && calificacion <= 10) {
            System.out.println("Excelente");
        } else if (calificacion >= 8) {
            System.out.println("Muy Bueno");
        } else if (calificacion >= 7) {
            System.out.println("Bueno");
        } else if (calificacion >= 5) {
            System.out.println("Regular");
        } else if (calificacion >= 0) {
            System.out.println("Deficiente");
        } else {
            System.out.println("Calificación fuera de rango.");
        }

    }
    
}
