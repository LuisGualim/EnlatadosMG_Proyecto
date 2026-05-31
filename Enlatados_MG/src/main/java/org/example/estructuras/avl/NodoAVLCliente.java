package org.example.estructuras.avl;

import org.example.entity.Cliente;

public class NodoAVLCliente {

    private Cliente cliente;
    private NodoAVLCliente izquierda;
    private NodoAVLCliente derecha;
    private int altura;

    public NodoAVLCliente(Cliente cliente) {
        this.cliente = cliente;
        this.altura = 1;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public NodoAVLCliente getIzquierda() {
        return izquierda;
    }

    public void setIzquierda(NodoAVLCliente izquierda) {
        this.izquierda = izquierda;
    }

    public NodoAVLCliente getDerecha() {
        return derecha;
    }

    public void setDerecha(NodoAVLCliente derecha) {
        this.derecha = derecha;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }


}