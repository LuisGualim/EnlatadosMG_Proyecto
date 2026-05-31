import org.example.estructuras.listas.ListaCajasPedido;
import org.example.entity.*;
import org.junit.Test;

import java.time.LocalDateTime;

import static org.junit.Assert.*;

public class PedidoTest {

    @Test
    public void debeCrearPedidoPendiente() {
        Cliente cliente = new Cliente(1, "Carlos", "Ramírez", "5555", "Guatemala");
        Repartidor repartidor = new Repartidor(2, "Luis", "Pérez", "A", "5555");
        Vehiculo vehiculo = new Vehiculo("P001ABC", "Toyota", "Hilux", "Blanco", 2020);

        ListaCajasPedido cajas = new ListaCajasPedido();
        cajas.insertar(new CajaAlmacen(1, LocalDateTime.now()));
        cajas.insertar(new CajaAlmacen(2, LocalDateTime.now()));

        Pedido pedido = new Pedido(
                1,
                "Guatemala",
                "Escuintla",
                cliente,
                repartidor,
                vehiculo,
                cajas
        );

        assertEquals(1, pedido.getNumeroPedido());
        assertEquals("Pendiente", pedido.getEstado());
        assertEquals(2, pedido.getNumeroCajas());
    }

    @Test
    public void debeCompletarPedido() {
        Cliente cliente = new Cliente(1, "Carlos", "Ramírez", "5555", "Guatemala");
        Repartidor repartidor = new Repartidor(2, "Luis", "Pérez", "A", "5555");
        Vehiculo vehiculo = new Vehiculo("P001ABC", "Toyota", "Hilux", "Blanco", 2020);

        ListaCajasPedido cajas = new ListaCajasPedido();

        Pedido pedido = new Pedido(
                1,
                "Guatemala",
                "Escuintla",
                cliente,
                repartidor,
                vehiculo,
                cajas
        );

        pedido.completarPedido();

        assertEquals("Completado", pedido.getEstado());
    }
}