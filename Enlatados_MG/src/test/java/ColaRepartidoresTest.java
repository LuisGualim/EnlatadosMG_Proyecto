import org.example.estructuras.colas.ColaRepartidores;
import org.example.entity.Repartidor;
import org.junit.Test;

import static org.junit.Assert.*;

public class ColaRepartidoresTest {

    @Test
    public void debeEncolarRepartidor() {
        ColaRepartidores cola = new ColaRepartidores();

        cola.encolar(new Repartidor(1001, "Carlos", "Ramírez", "A", "5555-1111"));

        assertFalse(cola.estaVacia());
        assertEquals(1, cola.getTamanio());
        assertEquals(1001, cola.verFrente().getCui());
    }

    @Test
    public void debeDesencolarConComportamientoFIFO() {
        ColaRepartidores cola = new ColaRepartidores();

        cola.encolar(new Repartidor(1001, "Carlos", "Ramírez", "A", "5555-1111"));
        cola.encolar(new Repartidor(1002, "María", "López", "B", "5555-2222"));

        Repartidor repartidor = cola.desencolar();

        assertNotNull(repartidor);
        assertEquals(1001, repartidor.getCui());
        assertEquals(1, cola.getTamanio());
        assertEquals(1002, cola.verFrente().getCui());
    }

    @Test
    public void debeRetornarNullSiColaEstaVacia() {
        ColaRepartidores cola = new ColaRepartidores();

        Repartidor repartidor = cola.desencolar();

        assertNull(repartidor);
        assertTrue(cola.estaVacia());
    }

    @Test
    public void debePermitirRetornarRepartidorALaCola() {
        ColaRepartidores cola = new ColaRepartidores();

        Repartidor repartidor1 = new Repartidor(1001, "Carlos", "Ramírez", "A", "5555-1111");
        Repartidor repartidor2 = new Repartidor(1002, "María", "López", "B", "5555-2222");

        cola.encolar(repartidor1);
        cola.encolar(repartidor2);

        Repartidor asignado = cola.desencolar();
        cola.encolar(asignado);

        assertEquals(2, cola.getTamanio());
        assertEquals(1002, cola.verFrente().getCui());
    }
}