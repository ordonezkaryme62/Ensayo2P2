
package javaapplication3;

import java.util.Scanner;

/**
 *
 * @author [Karyme Nohelya Ordoñez Solano]
 */
public class Traduccion2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número entero: ");
        int num1 = sc.nextInt();
        System.out.print("Ingrese el segundo número entero: ");
        int num2 = sc.nextInt();
        int suma = num1 + num2;
        int resta = num1 - num2;
        int multiplicacion = num1 * num2;
        System.out.println("\n--- Resultados ---");
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);
        if (num2 != 0) {
            double division = (double) num1 / num2;
            int residuo = num1 % num2;
            System.out.println("División: " + division);
            System.out.println("Residuo: " + residuo);
        } else {
            System.out.println("División: no es posible dividir entre 0.");
            System.out.println("Residuo: no es posible calcular el residuo entre 0.");
        }
    }
    
}
