package com.example.solid.statespringejemplo.state;

import com.example.solid.statespringejemplo.context.Pedido;

public class EstadoEnviada implements EstadoPedido {
    @Override
    public void siguiente(Pedido pedido) {
        pedido.setEstado(new EstadoEntregada());
        System.out.println("El pedido ha sido ENTREGADO.");
    }

    @Override
    public void anterior(Pedido pedido) {
        pedido.setEstado(new EstadoPagada());
        System.out.println("Envío cancelado. Pedido vuelto a PAGADA.");
    }

    @Override
    public String getNombre() { return "ENVIADA"; }
}