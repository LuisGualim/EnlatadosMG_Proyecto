package org.example.estructuras.colas;

import org.example.entity.Repartidor;

public class NodoRepartidor {

    private Repartidor repartidor;
    private NodoRepartidor siguiente;

    public NodoRepartidor(Repartidor repartidor) {
        this.repartidor = repartidor;
        this.siguiente = null;
    }

    public Repartidor getRepartidor() {
        return repartidor;
    }

    public NodoRepartidor getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoRepartidor siguiente) {
        this.siguiente = siguiente;
    }
}