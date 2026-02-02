package ui;

import model.Pedido;
import model.pedidoComida;
import model.pedidoEncomienda;
import model.pedidoExpress;
import controller.controladorDeEnvios;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        controladorDeEnvios controlador = new controladorDeEnvios();

        Pedido p1 = new pedidoComida("C001", "Calle Egipto 620", "Comida", 4.0, true);
        Pedido p2 = new pedidoEncomienda("E001", "Av. Las Lagunas 783", "Encomienda", 6.0, true);
        Pedido p3 = new pedidoExpress("EX002", "Av. Los Troncos 889", "Express", 3.0, true);
        Pedido p4 = new pedidoComida("C002", "Calle Roble 15", "Comida", 2.0, true);
        Pedido p5 = new pedidoExpress("EX003", "Av. Pino 42", "Express", 7.0, false);

        System.out.println("\n--- RESUMEN DE PEDIDOS ---");
        List<Pedido> todosPedidos = Arrays.asList(p1, p2, p3, p4, p5);
        for (Pedido p : todosPedidos) {
            p.mostrarResumen();
            System.out.println("Tiempo estimado de entrega: " + p.calcularTiempoEntrega() + " minutos\n");
        }

        Repartidor r1 = new Repartidor("Juan", Arrays.asList(p1, p4));
        Repartidor r2 = new Repartidor("Carlos", Arrays.asList(p2));
        Repartidor r3 = new Repartidor("María", Arrays.asList(p3, p5));

        ExecutorService executor = Executors.newFixedThreadPool(3);
        executor.submit(r1);
        executor.submit(r2);
        executor.submit(r3);
        executor.shutdown();

        controlador.despachar(p1);
        controlador.cancelar(p2);
        controlador.despachar(p3);
        controlador.despachar(p4);
        controlador.cancelar(p5);

        try {
            while (!executor.isTerminated()) {
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        System.out.println("\n--- HISTORIAL DE PEDIDOS ---");
        controlador.verHistorial();
    }


    static class Repartidor implements Runnable {
        private String nombre;
        private List<Pedido> pedidos;

        public Repartidor(String nombre, List<Pedido> pedidos) {
            this.nombre = nombre;
            this.pedidos = pedidos;
        }

        @Override
        public void run() {
            Random rand = new Random();
            for (Pedido p : pedidos) {
                System.out.println("Repartidor " + nombre + " entregando pedido ID: " + p.getIdPedido() + " a " + p.getDireccionPedido());
                try {

                    Thread.sleep((rand.nextInt(3) + 1) * 1000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("Pedido ID: " + p.getIdPedido() + " entregado por " + nombre);
            }
        }
    }
}
