package com.example.solid.statespringejemplo.state;

import com.example.solid.statespringejemplo.context.Pedido;

public class EstadoNueva implements EstadoPedido {
    @Override
    public void siguiente(Pedido pedido) {
        pedido.setEstado(new EstadoPagada());
        System.out.println("El pedido ha sido PAGADO.");
    }

    @Override
    public void anterior(Pedido pedido) {
        System.out.println("El pedido está en su estado inicial.");
    }

    @Override
    public String getNombre() { return "NUEVA"; }
}