package coleccionesArrayList;  // Asegúrate que coincide con tu carpeta

import java.util.ArrayList;

public class Problema03 {
    public static void main(String[] args) {

        ArrayList<String> nombres = new ArrayList<>();

        nombres.add("Ana");
        nombres.add("Bruno");
        nombres.add("Carlos");
        nombres.add("Diana");
        nombres.add("Elena");

        System.out.println("Lista completa:");
        for (String n : nombres) {
            System.out.println(n);
        }

        nombres.remove(2);

        System.out.println("\nLista después de eliminar el tercer nombre:");
        for (String n : nombres) {
            System.out.println(n);
        }
    }
}