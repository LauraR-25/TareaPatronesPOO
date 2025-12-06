package estructural;

import java.util.Scanner;

public class DemoEstructural {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Demo: Patrón Decorator (Estructural) - ingreso interactivo");

        Cafe cafe = new CafeSimple();
        System.out.println("Base: " + cafe.getDescripcion() + " -> $" + cafe.getCosto());

        System.out.print("¿Agregar leche? (s/n) [n]: ");
        if (sc.nextLine().trim().toLowerCase().startsWith("s")) {
            cafe = new ConLeche(cafe);
            System.out.println("Actual: " + cafe.getDescripcion() + " -> $" + cafe.getCosto());
        }

        System.out.print("¿Agregar chocolate? (s/n) [n]: ");
        if (sc.nextLine().trim().toLowerCase().startsWith("s")) {
            cafe = new ConChocolate(cafe);
            System.out.println("Actual: " + cafe.getDescripcion() + " -> $" + cafe.getCosto());
        }

        System.out.println("Café final: " + cafe.getDescripcion() + " -> $" + cafe.getCosto());
        sc.close();
    }
}
