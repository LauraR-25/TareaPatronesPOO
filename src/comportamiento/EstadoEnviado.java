package comportamiento;

public class EstadoEnviado implements EstadoPedido {
    @Override
    public void avanzar(Pedido pedido) {
        System.out.println("Pedido: ya está Enviado. No hay más transiciones.");
    }

    @Override
    public String getNombre() {
        return "Enviado";
    }
}
