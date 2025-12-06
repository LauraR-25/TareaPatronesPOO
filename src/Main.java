import creacional.Pizza;
import creacional.PizzaBuilder;
import creacional.PizzaDirector;
import estructural.Cafe;
import estructural.CafeSimple;
import estructural.ConChocolate;
import estructural.ConLeche;
import comportamiento.Pedido;

public class Main {
    public static void main(String[] args) {
        System.out.println("== Patrón Creacional: Builder ==");
        PizzaBuilder builder = new PizzaBuilder();
        PizzaDirector director = new PizzaDirector(builder);

        Pizza hawaiana = director.buildHawaiana();
        Pizza pepperoni = director.buildPepperoni();
        Pizza simple = director.buildSimple();

        System.out.println(hawaiana);
        System.out.println(pepperoni);
        System.out.println(simple);

        System.out.println();
        System.out.println("== Patrón Estructural: Decorator ==");
        Cafe cafe = new CafeSimple();
        System.out.println(cafe.getDescripcion() + " -> $" + cafe.getCosto());

        cafe = new ConLeche(cafe);
        System.out.println(cafe.getDescripcion() + " -> $" + cafe.getCosto());

        cafe = new ConChocolate(cafe);
        System.out.println(cafe.getDescripcion() + " -> $" + cafe.getCosto());

        System.out.println();
        System.out.println("== Patrón de Comportamiento: State ==");
        Pedido pedido = new Pedido("12345");
        System.out.println(pedido);
        pedido.avanzarEstado(); // Nuevo -> Procesando
        System.out.println(pedido);
        pedido.avanzarEstado(); // Procesando -> Enviado
        System.out.println(pedido);
        pedido.avanzarEstado(); // Enviado -> no cambia
        System.out.println(pedido);
    }
}
