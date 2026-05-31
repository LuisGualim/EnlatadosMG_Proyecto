import org.example.estructuras.colas.ColaVehiculos;
import org.example.entity.Vehiculo;
import org.junit.Test;

import static org.junit.Assert.*;

public class ColaVehiculosTest {

    @Test
    public void debeEncolarVehiculo() {
        ColaVehiculos cola = new ColaVehiculos();

        cola.encolar(new Vehiculo("P001ABC", "Toyota", "Hilux", "Blanco", 2020));

        assertFalse(cola.estaVacia());
        assertEquals(1, cola.getTamanio());
        assertEquals("P001ABC", cola.verFrente().getPlaca());
    }

    @Test
    public void debeDesencolarConComportamientoFIFO() {
        ColaVehiculos cola = new ColaVehiculos();

        cola.encolar(new Vehiculo("P001ABC", "Toyota", "Hilux", "Blanco", 2020));
        cola.encolar(new Vehiculo("P002DEF", "Nissan", "Frontier", "Gris", 2021));

        Vehiculo vehiculo = cola.desencolar();

        assertNotNull(vehiculo);
        assertEquals("P001ABC", vehiculo.getPlaca());
        assertEquals(1, cola.getTamanio());
        assertEquals("P002DEF", cola.verFrente().getPlaca());
    }

    @Test
    public void debeRetornarNullSiColaEstaVacia() {
        ColaVehiculos cola = new ColaVehiculos();

        Vehiculo vehiculo = cola.desencolar();

        assertNull(vehiculo);
        assertTrue(cola.estaVacia());
    }

    @Test
    public void debePermitirRetornarVehiculoALaCola() {
        ColaVehiculos cola = new ColaVehiculos();

        Vehiculo vehiculo1 = new Vehiculo("P001ABC", "Toyota", "Hilux", "Blanco", 2020);
        Vehiculo vehiculo2 = new Vehiculo("P002DEF", "Nissan", "Frontier", "Gris", 2021);

        cola.encolar(vehiculo1);
        cola.encolar(vehiculo2);

        Vehiculo asignado = cola.desencolar();
        cola.encolar(asignado);

        assertEquals(2, cola.getTamanio());
        assertEquals("P002DEF", cola.verFrente().getPlaca());
    }
}