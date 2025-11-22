package com.example.solid.statespringejemplo.state;

import com.example.solid.statespringejemplo.context.Pedido;

public class EstadoPagada implements EstadoPedido {
    @Override
    public void siguiente(Pedido pedido) {
        pedido.setEstado(new EstadoEnviada());
        System.out.println("El pedido ha sido ENVIADO.");
    }

    @Override
    public void anterior(Pedido pedido) {
        pedido.setEstado(new EstadoNueva());
        System.out.println("El pago ha sido cancelado. Pedido vuelto a NUEVA.");
    }

    @Override
    public String getNombre() { return "PAGADA"; }
}