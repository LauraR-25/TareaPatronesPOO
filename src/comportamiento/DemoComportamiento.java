package comportamiento;

import java.util.Scanner;

public class DemoComportamiento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Demo: Patrón State (Comportamiento) - ingreso interactivo");
        System.out.print("ID del pedido [C-1]: ");
        String id = sc.nextLine().trim();
        if (id.isEmpty()) id = "C-1";

        Pedido pedido = new Pedido(id);
        while (true) {
            System.out.println(pedido);
            System.out.print("¿Avanzar estado? (s/n) [n]: ");
            String opt = sc.nextLine().trim().toLowerCase();
            if (opt.startsWith("s")) {
                pedido.avanzarEstado();
            } else {
                break;
            }
        }
        System.out.println("Estado final: " + pedido);
        sc.close();
    }
}
