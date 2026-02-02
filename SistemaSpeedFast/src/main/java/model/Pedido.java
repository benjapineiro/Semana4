package model;

public abstract class Pedido {
    private String idPedido;
    private String direccionPedido;
    private String tipoPedido;
    private double distanciaKm;

    public Pedido(String idPedido, String direccionPedido, String tipoPedido, double distanciaKm) {
        this.idPedido = idPedido;
        this.direccionPedido = direccionPedido;
        this.tipoPedido = tipoPedido;
        this.distanciaKm = distanciaKm;
    }

    public String getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(String idPedido) {
        this.idPedido = idPedido;
    }

    public String getDireccionPedido() {
        return direccionPedido;
    }

    public void setDireccionPedido(String direccionPedido) {
        this.direccionPedido = direccionPedido;
    }

    public String getTipoPedido() {
        return tipoPedido;
    }

    public void setTipoPedido(String tipoPedido) {
        this.tipoPedido = tipoPedido;
    }

    public double getDistanciaKm(){
        return distanciaKm;
    }
    public void setDistanciaKm(double distanciaKm){
        this.distanciaKm = distanciaKm;
    }


    public void asignarRepartidor(){
        System.out.println("Asignando repartidor...");
    }

    public void asignarRepartidor(String nombreRepartidor){
        System.out.println("Su pedido ha sido asignado a: " + nombreRepartidor);
    }

    public void mostrarResumen(){
        System.out.println("--- INFORMACION DEL PEDIDO ---");
        System.out.println("ID Pedido: " + idPedido);
        System.out.println("Direccion: " + direccionPedido);
        System.out.println("Distancia: " + distanciaKm + " Km");
        System.out.println();
    }

    public abstract double calcularTiempoEntrega();

}

