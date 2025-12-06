package comportamiento;

public class EstadoNuevo implements EstadoPedido {
    @Override
    public void avanzar(Pedido pedido) {
        System.out.println("Pedido: cambiando de Nuevo a Procesando");
        pedido.setEstado(new EstadoProcesando());
    }

    @Override
    public String getNombre() {
        return "Nuevo";
    }
}
