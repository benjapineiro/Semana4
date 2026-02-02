package model;

public class pedidoEncomienda extends Pedido{

    private boolean pesoEmbalajeValido;

    public pedidoEncomienda(String idPedido, String direccionPedido, String tipoPedido, double distanciaKm, boolean pesoEmbalajeValido){
        super(idPedido, direccionPedido, tipoPedido, distanciaKm);
        this.pesoEmbalajeValido = pesoEmbalajeValido;
    }

    public boolean getPesoEmbalajeValido(){
        return pesoEmbalajeValido;
    }
    public void setPesoEmbalajeValido(){
        this.pesoEmbalajeValido = pesoEmbalajeValido;
    }


    @Override
    public void asignarRepartidor(){
        System.out.println("\n[PEDIDO DE COMIDA]");
        System.out.println("Asignando repartidor...");
        if (pesoEmbalajeValido){
            System.out.println("El peso y embalaje del pedido son validos.");

        } else {
            System.out.println("ERROR: No se puede asignar repartidor.");
        }
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor){
        System.out.println("\n[PEDIDO ENCOMIENDA]");
        System.out.println("Asignando repartidor...");
        System.out.println("Su pedido ha sido asignado a: " + nombreRepartidor);
        if (pesoEmbalajeValido){
            System.out.println("El peso y embalaje del pedido son validos.");

        } else {
            System.out.println("ERROR: No se puede asignar repartidor.");
        }
    }

    @Override
    public void mostrarResumen(){
        System.out.println("--- INFORMACION DEL PEDIDO ---");
        System.out.println("ID Pedido: " + getIdPedido());
        System.out.println("Direccion: " + getDireccionPedido());
        System.out.println("Distancia: " + getDistanciaKm() + " Km");
        System.out.println();
    }


    @Override
    public double calcularTiempoEntrega(){
        double tiempo = 20 + (1.5 * getDistanciaKm());
        return Math.round(tiempo);

    }

}

