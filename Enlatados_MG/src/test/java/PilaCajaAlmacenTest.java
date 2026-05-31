import org.example.estructuras.pilas.PilaCajaAlmacen;
import org.example.entity.CajaAlmacen;
import org.junit.Test;

import static org.junit.Assert.*;

public class PilaCajaAlmacenTest {

    @Test
    public void debeAgregarCajaAlAlmacen() {
        PilaCajaAlmacen pila = new PilaCajaAlmacen();

        pila.push();

        assertFalse(pila.estaVacia());
        assertEquals(1, pila.getTamanio());
        assertNotNull(pila.peek());
    }

    @Test
    public void debeExtraerCajaConComportamientoLIFO() {
        PilaCajaAlmacen pila = new PilaCajaAlmacen();

        pila.push();
        pila.push();
        pila.push();

        CajaAlmacen cajaExtraida = pila.pop();

        assertNotNull(cajaExtraida);
        assertEquals(3, cajaExtraida.getCorrelativo());
        assertEquals(2, pila.getTamanio());
    }

    @Test
    public void debeRetornarNullSiElAlmacenEstaVacio() {
        PilaCajaAlmacen pila = new PilaCajaAlmacen();

        CajaAlmacen cajaExtraida = pila.pop();

        assertNull(cajaExtraida);
        assertTrue(pila.estaVacia());
    }

    @Test
    public void debeCargarCajasInicialesEnAlmacen() {
        PilaCajaAlmacen pila = new PilaCajaAlmacen();

        pila.cargarCajasIniciales(10);

        assertEquals(10, pila.getTamanio());
        assertEquals(10, pila.peek().getCorrelativo());
    }
}