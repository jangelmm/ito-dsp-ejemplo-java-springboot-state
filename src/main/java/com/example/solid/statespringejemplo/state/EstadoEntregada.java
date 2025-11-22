package com.example.solid.statespringejemplo.state;

import com.example.solid.statespringejemplo.context.Pedido;

public class EstadoEntregada implements EstadoPedido {
    @Override
    public void siguiente(Pedido pedido) {
        System.out.println("El pedido ya está finalizado.");
    }

    @Override
    public void anterior(Pedido pedido) {
        System.out.println("No se puede devolver un pedido entregado (por ahora).");
    }

    @Override
    public String getNombre() { return "ENTREGADA"; }
}