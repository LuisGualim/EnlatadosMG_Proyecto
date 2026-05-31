package org.example.estructuras.listas;
import java.util.ArrayList;
import java.util.List;
import org.example.entity.Pedido;

public class ListaPedidos {

    private NodoPedido cabeza;
    private int tamanio;

    public ListaPedidos() {
        this.cabeza = null;
        this.tamanio = 0;
    }

    public void insertar(Pedido pedido) {
        NodoPedido nuevo = new NodoPedido(pedido);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoPedido actual = cabeza;

            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }

            actual.setSiguiente(nuevo);
        }

        tamanio++;
    }

    public Pedido buscarPorNumero(int numeroPedido) {
        NodoPedido actual = cabeza;

        while (actual != null) {
            if (actual.getPedido().getNumeroPedido() == numeroPedido) {
                return actual.getPedido();
            }

            actual = actual.getSiguiente();
        }

        return null;
    }

    public boolean completarPedido(int numeroPedido) {
        Pedido pedido = buscarPorNumero(numeroPedido);

        if (pedido == null) {
            return false;
        }

        pedido.completarPedido();
        return true;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void mostrar() {
        NodoPedido actual = cabeza;

        while (actual != null) {
            System.out.println(actual.getPedido());
            actual = actual.getSiguiente();
        }
    }
    public List<Pedido> obtenerTodos() {
        List<Pedido> pedidos = new ArrayList<>();

        NodoPedido actual = cabeza;

        while (actual != null) {
            pedidos.add(actual.getPedido());
            actual = actual.getSiguiente();
        }

        return pedidos;
    }
}