package divisionCero;

import java.util.InputMismatchException;

import java.util.Scanner;

public class DivisionCero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double num1 = 0;
        double num2 = 0;
        boolean entradaValida = false;

        // Solicitar el primer número (manejo de errores)
        while (!entradaValida) {
            try {
                System.out.print("Ingrese el primer número: ");
                num1 = scanner.nextDouble();
                entradaValida = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: entrada inválida. Debes ingresar un número.");
                scanner.nextLine(); // limpiar el buffer del scanner
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
                scanner.nextLine();
            }
        }

        entradaValida = false; // reiniciar la bandera para el segundo número

        // Solicitar el segundo número (manejo de errores y división entre cero)
        while (!entradaValida) {
            try {
                System.out.print("Ingrese el segundo número (no puede ser cero): ");
                num2 = scanner.nextDouble();

                if (num2 == 0) {
                    throw new ArithmeticException("división entre cero");
                }

                entradaValida = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: entrada inválida. Debes ingresar un número.");
                scanner.nextLine();
            } catch (ArithmeticException e) {
                System.out.println("Error: división entre cero no permitida.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
                scanner.nextLine();
            }
        }

        // Realizamos la división segura
        try {
            double resultado = num1 / num2;
            System.out.println("El resultado de la división es: " + resultado);
        } catch (Exception e) {
            System.out.println("Error inesperado al realizar la división: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
