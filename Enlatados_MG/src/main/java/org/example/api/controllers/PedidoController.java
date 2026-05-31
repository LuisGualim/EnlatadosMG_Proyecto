package org.example.api.controllers;

import org.example.api.dto.CrearPedido;
import org.example.api.service.Services;
import org.example.api.service.PedidoService;
import org.example.entity.Pedido;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final Services dataService;
    private final PedidoService pedidoService;

    public PedidoController(
            Services dataService,
            PedidoService pedidoService) {

        this.dataService = dataService;
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> obtenerPedidos() {

        return ResponseEntity.ok(
                dataService.getListaPedidos().obtenerTodos()
        );
    }

    @GetMapping("/{numeroPedido}")
    public ResponseEntity<Pedido> obtenerPedidoPorNumero(
            @PathVariable int numeroPedido) {

        Pedido pedido = dataService
                .getListaPedidos()
                .buscarPorNumero(numeroPedido);

        if (pedido == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(pedido);
    }

    @PostMapping
    public ResponseEntity<?> crearPedido(
            @RequestBody CrearPedido request) {

        Pedido pedido = pedidoService.crearPedido(request);

        if (pedido == null) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("No se pudo crear el pedido");
        }

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(pedido);
    }

    @PutMapping("/{numeroPedido}/completar")
    public ResponseEntity<String> completarPedido(
            @PathVariable int numeroPedido) {

        boolean completado = pedidoService
                .completarPedido(numeroPedido);

        if (!completado) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Pedido no encontrado");
        }

        return ResponseEntity.ok(
                "Pedido completado correctamente"
        );
    }
}