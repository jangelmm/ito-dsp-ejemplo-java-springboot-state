package com.example.solid.statespringejemplo.state;

import com.example.solid.statespringejemplo.context.Pedido;

public interface EstadoPedido {
    void siguiente(Pedido pedido);
    void anterior(Pedido pedido);
    String getNombre();
}