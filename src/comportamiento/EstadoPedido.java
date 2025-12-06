package comportamiento;

public interface EstadoPedido {
    void avanzar(Pedido pedido);
    String getNombre();
}
