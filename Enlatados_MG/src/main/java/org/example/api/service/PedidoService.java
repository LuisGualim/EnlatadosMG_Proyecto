package org.example.api.service;

import org.example.api.dto.CrearPedido;
import org.example.entity.*;
import org.example.estructuras.listas.ListaCajasPedido;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    private final Services dataService;
    private int contadorPedidos = 1;

    public PedidoService(Services dataService) {
        this.dataService = dataService;
    }

    public Pedido crearPedido(CrearPedido request) {

        Cliente cliente = dataService
                .getArbolClientes()
                .buscar(request.getCuiCliente());

        if (cliente == null) {
            return null;
        }

        if (dataService.getPilaCajaAlmacen().getTamanio() < request.getCantidadCajas()) {
            return null;
        }

        Repartidor repartidor = dataService
                .getColaRepartidores()
                .desencolar();

        Vehiculo vehiculo = dataService
                .getColaVehiculos()
                .desencolar();

        if (repartidor == null || vehiculo == null) {
            return null;
        }

        ListaCajasPedido cajasPedido = new ListaCajasPedido();

        for (int i = 0; i < request.getCantidadCajas(); i++) {
            CajaAlmacen caja = dataService
                    .getPilaCajaAlmacen()
                    .pop();

            cajasPedido.insertar(caja);
        }

        Pedido pedido = new Pedido(
                contadorPedidos,
                request.getDepartamentoOrigen(),
                request.getDepartamentoDestino(),
                cliente,
                repartidor,
                vehiculo,
                cajasPedido
        );

        dataService.getListaPedidos().insertar(pedido);

        contadorPedidos++;

        return pedido;
    }

    public boolean completarPedido(int numeroPedido) {

        Pedido pedido = dataService
                .getListaPedidos()
                .buscarPorNumero(numeroPedido);

        if (pedido == null) {
            return false;
        }

        if ("Completado".equalsIgnoreCase(pedido.getEstado())) {
            return false;
        }

        pedido.completarPedido();

        dataService
                .getColaRepartidores()
                .encolar(pedido.getRepartidor());

        dataService
                .getColaVehiculos()
                .encolar(pedido.getVehiculo());

        return true;
    }
}