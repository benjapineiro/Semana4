package model;

import java.util.List;
import java.util.Random;

public class Repartidor implements Runnable {
    private String nombre;
    private List<Pedido> pedidosAsignados;
    private Random random = new Random();

    public Repartidor(String nombre, List<Pedido> pedidosAsignados) {
        this.nombre = nombre;
        this.pedidosAsignados = pedidosAsignados;
    }

    @Override
    public void run() {
        System.out.println("Repartidor " + nombre + " iniciando entregas...");
        for (Pedido p : pedidosAsignados) {
            System.out.println("Entregando pedido ID: " + p.getIdPedido() + " a " + p.getDireccionPedido());
            try {

                int tiempo = (int) p.calcularTiempoEntrega() + random.nextInt(5);
                Thread.sleep(tiempo * 100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Pedido ID: " + p.getIdPedido() + " entregado por " + nombre);
        }
        System.out.println("Repartidor " + nombre + " terminó todas las entregas.\n");
    }
}

