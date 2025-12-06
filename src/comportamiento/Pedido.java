package comportamiento;

public class Pedido {
    private EstadoPedido estado;
    private final String id;

    public Pedido(String id) {
        this.id = id;
        this.estado = new EstadoNuevo();
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public String getEstadoNombre() {
        return estado.getNombre();
    }

    public void avanzarEstado() {
        estado.avanzar(this);
    }

    @Override
    public String toString() {
        return "Pedido[" + id + "] Estado=" + getEstadoNombre();
    }
}
