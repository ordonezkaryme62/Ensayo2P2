
package traduccion8;

import java.util.Scanner;

/**
 *
 * @author [Karme Nohelya Ordoñez Solano]
 */
public class Traduccion8 {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        final String CONTRASENA_CORRECTA = "java2026";
        String contrasena;

        do {
            System.out.print("Ingrese la contraseña: ");
            contrasena = sc.nextLine();
        } while (!contrasena.equals(CONTRASENA_CORRECTA));

        System.out.println("Acceso concedido.");

    }
    
}
