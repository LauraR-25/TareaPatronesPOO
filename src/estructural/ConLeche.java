package estructural;

public class ConLeche extends DecoradorCafe {
    public ConLeche(Cafe cafe) {
        super(cafe);
    }

    @Override
    public String getDescripcion() {
        return cafe.getDescripcion() + ", con leche";
    }

    @Override
    public double getCosto() {
        return cafe.getCosto() + 0.3;
    }
}
