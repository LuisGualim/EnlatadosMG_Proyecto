import org.example.estructuras.listas.*;
import org.example.entity.*;
import org.junit.Test;

import java.time.LocalDateTime;

import static org.junit.Assert.*;

public class ListaPedidosTest {

    private Pedido crearPedidoPrueba(int numeroPedido) {
        Cliente cliente = new Cliente(1, "Carlos", "Ramírez", "5555", "Guatemala");
        Repartidor repartidor = new Repartidor(2, "Luis", "Pérez", "A", "5555");
        Vehiculo vehiculo = new Vehiculo("P001ABC", "Toyota", "Hilux", "Blanco", 2020);

        ListaCajasPedido cajas = new ListaCajasPedido();
        cajas.insertar(new CajaAlmacen(1, LocalDateTime.now()));

        return new Pedido(
                numeroPedido,
                "Guatemala",
                "Escuintla",
                cliente,
                repartidor,
                vehiculo,
                cajas
        );
    }

    @Test
    public void debeInsertarPedido() {
        ListaPedidos lista = new ListaPedidos();

        lista.insertar(crearPedidoPrueba(1));

        assertFalse(lista.estaVacia());
        assertEquals(1, lista.getTamanio());
    }

    @Test
    public void debeBuscarPedidoPorNumero() {
        ListaPedidos lista = new ListaPedidos();

        lista.insertar(crearPedidoPrueba(1));
        lista.insertar(crearPedidoPrueba(2));

        Pedido encontrado = lista.buscarPorNumero(2);

        assertNotNull(encontrado);
        assertEquals(2, encontrado.getNumeroPedido());
    }

    @Test
    public void debeRetornarNullSiPedidoNoExiste() {
        ListaPedidos lista = new ListaPedidos();

        lista.insertar(crearPedidoPrueba(1));

        Pedido encontrado = lista.buscarPorNumero(99);

        assertNull(encontrado);
    }

    @Test
    public void debeCompletarPedido() {
        ListaPedidos lista = new ListaPedidos();

        lista.insertar(crearPedidoPrueba(1));

        boolean completado = lista.completarPedido(1);
        Pedido pedido = lista.buscarPorNumero(1);

        assertTrue(completado);
        assertEquals("Completado", pedido.getEstado());
    }

    @Test
    public void debeRetornarFalseSiNoPuedeCompletarPedido() {
        ListaPedidos lista = new ListaPedidos();

        boolean completado = lista.completarPedido(50);

        assertFalse(completado);
    }
}