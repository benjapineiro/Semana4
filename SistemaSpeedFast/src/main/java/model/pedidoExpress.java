package model;

public class pedidoExpress extends Pedido {

    private boolean esPrioritario;

    public pedidoExpress(String idPedido, String direccionPedido, String tipoPedido, double distanciaKm, boolean esPrioritario) {
        super(idPedido, direccionPedido, tipoPedido, distanciaKm);
        this.esPrioritario = esPrioritario;
    }

    public boolean getEsPrioritario() {
        return esPrioritario;
    }

    public void setEsPrioritario(boolean esPrioritario) {
        this.esPrioritario = esPrioritario;
    }

    @Override
    public void asignarRepartidor() {
        System.out.println("\n[PEDIDO EXPRESS]");
        System.out.println("Asignando repartidor...");
        if (esPrioritario) {
            System.out.println("Su pedido ha sido catalogado como prioritario.");

        } else {
            System.out.println("ERROR: No se puede encontrar repartidor.");
        }
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("\n[PEDIDO EXPRESS]");
        System.out.println("Asignando repartidor...");
        System.out.println("Su pedido ha sido asignado a: " + nombreRepartidor);
        if (esPrioritario) {
            System.out.println("Su pedido ha sido catalogado como prioritario.");

        } else {
            System.out.println("ERROR: No se puede encontrar repartidor.");
        }
    }

    @Override
    public void mostrarResumen() {
        System.out.println("--- INFORMACION DEL PEDIDO ---");
        System.out.println("ID Pedido: " + getIdPedido());
        System.out.println("Direccion: " + getDireccionPedido());
        System.out.println("Distancia: " + getDistanciaKm() + " Km");
        System.out.println();
    }


    @Override
    public double calcularTiempoEntrega() {
        double tiempo = 10;

        if (getDistanciaKm() > 5) {
            tiempo += 5;
        }

        return tiempo;
    }
}