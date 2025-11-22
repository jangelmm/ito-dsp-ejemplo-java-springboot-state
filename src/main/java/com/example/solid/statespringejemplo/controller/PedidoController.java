package com.example.solid.statespringejemplo.controller;

import com.example.solid.statespringejemplo.context.Pedido;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedido")
public class PedidoController {

    private final Pedido pedido = new Pedido(); // Instancia única para demo

    @GetMapping
    public String getStatus() {
        return "Estado actual: " + pedido.getStatus();
    }

    @PostMapping("/siguiente")
    public String siguienteEstado() {
        pedido.avanzar();
        return "Avanzado. Nuevo estado: " + pedido.getStatus();
    }

    @PostMapping("/anterior")
    public String anteriorEstado() {
        pedido.retroceder();
        return "Retrocedido. Nuevo estado: " + pedido.getStatus();
    }
}