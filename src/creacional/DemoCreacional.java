package creacional;

import java.util.Scanner;

public class DemoCreacional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Demo: Patrón Builder (Creacional) - ingreso interactivo");
        System.out.print("Tamaño (Pequeña/Mediana/Grande/Personal) [Mediana]: ");
        String size = sc.nextLine().trim();
        if (size.isEmpty()) size = "Mediana";

        PizzaBuilder builder = new PizzaBuilder().setSize(size);

        System.out.print("¿Agregar queso? (s/n) [n]: ");
        if (sc.nextLine().trim().toLowerCase().startsWith("s")) builder.addCheese();

        System.out.print("¿Agregar pepperoni? (s/n) [n]: ");
        if (sc.nextLine().trim().toLowerCase().startsWith("s")) builder.addPepperoni();

        System.out.print("¿Agregar tocino? (s/n) [n]: ");
        if (sc.nextLine().trim().toLowerCase().startsWith("s")) builder.addBacon();

        Pizza pizza = builder.build();
        System.out.println("Pizza creada: " + pizza);
        sc.close();
    }
}
