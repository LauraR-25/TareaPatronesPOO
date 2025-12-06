package creacional;

public class PizzaDirector {
    private final PizzaBuilder builder;

    public PizzaDirector(PizzaBuilder builder) {
        this.builder = builder;
    }

    public Pizza buildHawaiana() {
        return builder.setSize("Grande").addCheese().addBacon().build();
    }

    public Pizza buildPepperoni() {
        return builder.setSize("Mediana").addCheese().addPepperoni().build();
    }

    public Pizza buildSimple() {
        return builder.setSize("Pequeña").build();
    }
}
