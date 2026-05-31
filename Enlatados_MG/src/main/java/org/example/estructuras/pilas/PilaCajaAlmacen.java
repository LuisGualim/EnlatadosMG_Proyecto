package org.example.estructuras.pilas;
import java.util.ArrayList;
import java.util.List;
import org.example.entity.CajaAlmacen;

import java.time.LocalDateTime;

public class PilaCajaAlmacen {
    private NodoCajaAlmacen cima;
    private int contadorCorrelativo;
    private int tamanio;

    public PilaCajaAlmacen() {
        this.cima = null;
        this.contadorCorrelativo = 1;
        this.tamanio = 0;
    }

    public void push() {
        CajaAlmacen nuevaCaja = new CajaAlmacen(contadorCorrelativo, LocalDateTime.now());
        NodoCajaAlmacen nuevoNodo = new NodoCajaAlmacen(nuevaCaja);

        nuevoNodo.setSiguiente(cima);
        cima = nuevoNodo;

        contadorCorrelativo++;
        tamanio++;
    }

    public CajaAlmacen pop() {
        if (estaVacia()) {
            return null;
        }

        CajaAlmacen cajaExtraida = cima.getCajaAlmacen();
        cima = cima.getSiguiente();
        tamanio--;

        return cajaExtraida;
    }

    public CajaAlmacen peek() {
        if (estaVacia()) {
            return null;
        }

        return cima.getCajaAlmacen();
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void cargarCajasIniciales(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            push();
        }
    }

    public void mostrar() {
        NodoCajaAlmacen actual = cima;

        while (actual != null) {
            System.out.println(actual.getCajaAlmacen());
            actual = actual.getSiguiente();
        }
    }

    public List<CajaAlmacen> obtenerTodos() {
        List<CajaAlmacen> cajas = new ArrayList<>();

        NodoCajaAlmacen actual = cima;

        while (actual != null) {
            cajas.add(actual.getCajaAlmacen());
            actual = actual.getSiguiente();
        }

        return cajas;
    }
}