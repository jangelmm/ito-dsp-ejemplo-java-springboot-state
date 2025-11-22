package com.example.solid.statespringejemplo.context;

import com.example.solid.statespringejemplo.state.EstadoNueva;
import com.example.solid.statespringejemplo.state.EstadoPedido;

public class Pedido {
    private EstadoPedido estado;

    public Pedido() {
        // Estado inicial
        this.estado = new EstadoNueva();
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    // Métodos que delegan al estado actual
    public void avanzar() {
        estado.siguiente(this);
    }

    public void retroceder() {
        estado.anterior(this);
    }

    public String getStatus() {
        return estado.getNombre();
    }
}