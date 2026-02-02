package model;


public class pedidoComida extends Pedido{
    private boolean mochilaTermica;

    public pedidoComida(String idPedido, String direccionPedido, String tipoPedido, double distanciaKm, boolean mochilaTermica){
        super(idPedido, direccionPedido, tipoPedido, distanciaKm);
        this.mochilaTermica = mochilaTermica;
    }

    public boolean getmochilaTermica(){
        return mochilaTermica;
    }
    public void setMochilaTermica(boolean mochilaTermica){
        this.mochilaTermica = mochilaTermica;
    }


    @Override
    public void asignarRepartidor(){
        System.out.println("\n[PEDIDO DE COMIDA]");
        System.out.println("Asignando repartidor...");
        if (mochilaTermica){
            System.out.println("Repartidor asignado con mochila termica");

        } else {
            System.out.println("ERROR: No se puede asignar repartidor sin mochila termica");
        }
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor){
        System.out.println("\n[PEDIDO DE COMIDA]");
        System.out.println("Asignando repartidor...");
        System.out.println("Su pedido ha sido asignado a: " + nombreRepartidor);
        if (mochilaTermica){
            System.out.println("Repartidor asignado con mochila termica");

        } else {
            System.out.println("ERROR: No se puede asignar repartidor sin mochila termica");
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
    public double calcularTiempoEntrega() {
        return 15 + (2 * getDistanciaKm());
    }


}
