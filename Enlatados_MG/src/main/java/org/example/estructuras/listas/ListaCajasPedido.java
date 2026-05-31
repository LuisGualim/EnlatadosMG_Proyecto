package org.example.estructuras.listas;

import org.example.entity.CajaAlmacen;

import java.util.ArrayList;
import java.util.List;

public class ListaCajasPedido {

    private NodoCajaPedido cabeza;
    private int tamanio;

    public ListaCajasPedido() {
        this.cabeza = null;
        this.tamanio = 0;
    }

    public void insertar(CajaAlmacen caja) {
        NodoCajaPedido nuevo = new NodoCajaPedido(caja);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoCajaPedido actual = cabeza;

            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }

            actual.setSiguiente(nuevo);
        }

        tamanio++;
    }

    public int getTamanio() {
        return tamanio;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public List<CajaAlmacen> obtenerTodos() {
        List<CajaAlmacen> cajas = new ArrayList<>();

        NodoCajaPedido actual = cabeza;

        while (actual != null) {
            cajas.add(actual.getCaja());
            actual = actual.getSiguiente();
        }

        return cajas;
    }

    public void mostrar() {
        NodoCajaPedido actual = cabeza;

        while (actual != null) {
            System.out.println(actual.getCaja());
            actual = actual.getSiguiente();
        }
    }
}