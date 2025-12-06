package comportamiento;

public class EstadoProcesando implements EstadoPedido {
    @Override
    public void avanzar(Pedido pedido) {
        System.out.println("Pedido: cambiando de Procesando a Enviado");
        pedido.setEstado(new EstadoEnviado());
    }

    @Override
    public String getNombre() {
        return "Procesando";
    }
}
