package org.example.estructuras.pilas;

import org.example.entity.CajaAlmacen;

public class NodoCajaAlmacen {
    private CajaAlmacen cajaAlmacen;
    private NodoCajaAlmacen siguiente;

    public NodoCajaAlmacen(CajaAlmacen cajaAlmacen) {
        this.cajaAlmacen = cajaAlmacen;
        this.siguiente = null;
    }

    public CajaAlmacen getCajaAlmacen() {
        return cajaAlmacen;
    }

    public NodoCajaAlmacen getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoCajaAlmacen siguiente) {
        this.siguiente = siguiente;
    }
}