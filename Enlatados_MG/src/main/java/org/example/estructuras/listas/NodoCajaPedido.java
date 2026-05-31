package org.example.estructuras.listas;

import org.example.entity.CajaAlmacen;

public class NodoCajaPedido {

    private CajaAlmacen caja;
    private NodoCajaPedido siguiente;

    public NodoCajaPedido(CajaAlmacen caja) {
        this.caja = caja;
        this.siguiente = null;
    }

    public CajaAlmacen getCaja() {
        return caja;
    }

    public NodoCajaPedido getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoCajaPedido siguiente) {
        this.siguiente = siguiente;
    }
}