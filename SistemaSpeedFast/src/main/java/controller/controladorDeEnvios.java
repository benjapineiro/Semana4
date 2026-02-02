package controller;

import model.Pedido;
import java.util.ArrayList;
import java.util.List;
import interfaces.Despachable;
import interfaces.Cancelable;
import interfaces.Rastreable;

public class controladorDeEnvios implements Despachable, Cancelable, Rastreable {

    private List<Pedido> historialPedidos;

    public controladorDeEnvios() {
        this.historialPedidos = new ArrayList<>();
    }

    @Override
    public void despachar(Pedido pedido) {
        System.out.println("Despachando pedido ID: " + pedido.getIdPedido());
        historialPedidos.add(pedido);
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido cancelado ID: " + pedido.getIdPedido());
        historialPedidos.add(pedido);
    }

    @Override
    public void verHistorial() {
        System.out.println("Historial de pedidos");

        for (Pedido p : historialPedidos) {
            System.out.println();
            System.out.println("[" + p.getTipoPedido().toUpperCase() + "]");
            p.mostrarResumen();
        }
    }
}

