package estructural;

public class ConChocolate extends DecoradorCafe {
    public ConChocolate(Cafe cafe) {
        super(cafe);
    }

    @Override
    public String getDescripcion() {
        return cafe.getDescripcion() + ", con chocolate";
    }

    @Override
    public double getCosto() {
        return cafe.getCosto() + 0.5;
    }
}
