package org.example.entity;

import org.example.estructuras.listas.ListaCajasPedido;
import java.util.List;
import java.time.LocalDateTime;

public class Pedido {

    private int numeroPedido;
    private String departamentoOrigen;
    private String departamentoDestino;
    private LocalDateTime fechaHoraInicio;
    private Cliente cliente;
    private Repartidor repartidor;
    private Vehiculo vehiculo;
    private ListaCajasPedido cajasPedido;
    private String estado;

    public Pedido(int numeroPedido,
                  String departamentoOrigen,
                  String departamentoDestino,
                  Cliente cliente,
                  Repartidor repartidor,
                  Vehiculo vehiculo,
                  ListaCajasPedido cajasPedido) {

        this.numeroPedido = numeroPedido;
        this.departamentoOrigen = departamentoOrigen;
        this.departamentoDestino = departamentoDestino;
        this.fechaHoraInicio = LocalDateTime.now();
        this.cliente = cliente;
        this.repartidor = repartidor;
        this.vehiculo = vehiculo;
        this.cajasPedido = cajasPedido;
        this.estado = "Pendiente";
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public String getDepartamentoOrigen() {
        return departamentoOrigen;
    }

    public String getDepartamentoDestino() {
        return departamentoDestino;
    }

    public LocalDateTime getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Repartidor getRepartidor() {
        return repartidor;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public ListaCajasPedido getCajasPedido() {
        return cajasPedido;
    }

    public List<CajaAlmacen> getCajas() {
        return cajasPedido.obtenerTodos();
    }

    public int getNumeroCajas() {
        return cajasPedido.getTamanio();
    }

    public String getEstado() {
        return estado;
    }

    public void completarPedido() {
        this.estado = "Completado";
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "numeroPedido=" + numeroPedido +
                ", origen='" + departamentoOrigen + '\'' +
                ", destino='" + departamentoDestino + '\'' +
                ", cliente=" + cliente.getNombre() +
                ", repartidor=" + repartidor.getNombre() +
                ", vehiculo=" + vehiculo.getPlaca() +
                ", numeroCajas=" + getNumeroCajas() +
                ", estado='" + estado + '\'' +
                '}';
    }
}