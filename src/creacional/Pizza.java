package creacional;

public class Pizza {
    private final String size;
    private final boolean cheese;
    private final boolean pepperoni;
    private final boolean bacon;

    public Pizza(String size, boolean cheese, boolean pepperoni, boolean bacon) {
        this.size = size;
        this.cheese = cheese;
        this.pepperoni = pepperoni;
        this.bacon = bacon;
    }

    public String getSize() {
        return size;
    }

    public boolean hasCheese() {
        return cheese;
    }

    public boolean hasPepperoni() {
        return pepperoni;
    }

    public boolean hasBacon() {
        return bacon;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pizza (").append(size).append("): ");
        if (cheese) sb.append("Queso ");
        if (pepperoni) sb.append("Pepperoni ");
        if (bacon) sb.append("Tocino ");
        if (!cheese && !pepperoni && !bacon) sb.append("Sin ingredientes");
        return sb.toString();
    }
}
