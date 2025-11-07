package numeroNegativoExcepcion;

import java.util.Scanner;

public class ManejoExcepciones {

    // Clase de excepción personalizada como clase interna estática
    static class NumeroNegativoException extends Exception {
        public NumeroNegativoException(String mensaje) {
            super(mensaje);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero: ");

        try {
            String entrada = sc.nextLine();
            int numero = Integer.parseInt(entrada);

            if (numero < 0) {
                throw new NumeroNegativoException("Error: El número no puede ser negativo.");
            }

            System.out.println("Número ingresado correctamente: " + numero);

        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un valor numérico entero.");
        } catch (NumeroNegativoException e) {
            System.out.println(e.getMessage());
        } finally {
            sc.close();
        }
    }
}