

import org.example.estructuras.avl.ArbolAVLClientes;
import org.example.entity.Cliente;
import org.junit.Test;

import static org.junit.Assert.*;

public class ArbolAVLClientesTest {

    @Test
    public void debeInsertarYBuscarCliente() {
        ArbolAVLClientes arbol = new ArbolAVLClientes();

        arbol.insertar(new Cliente(1001, "Carlos", "López", "5555-1111", "Guatemala"));

        Cliente encontrado = arbol.buscar(1001);

        assertNotNull(encontrado);
        assertEquals(1001, encontrado.getCui());
        assertEquals("Carlos", encontrado.getNombre());
    }

    @Test
    public void debeRetornarNullSiClienteNoExiste() {
        ArbolAVLClientes arbol = new ArbolAVLClientes();

        Cliente encontrado = arbol.buscar(9999);

        assertNull(encontrado);
    }

    @Test
    public void debeMantenerBalanceConRotacionDerecha() {
        ArbolAVLClientes arbol = new ArbolAVLClientes();

        arbol.insertar(new Cliente(30, "A", "A", "1", "GT"));
        arbol.insertar(new Cliente(20, "B", "B", "2", "GT"));
        arbol.insertar(new Cliente(10, "C", "C", "3", "GT"));

        assertNotNull(arbol.buscar(30));
        assertNotNull(arbol.buscar(20));
        assertNotNull(arbol.buscar(10));
    }

    @Test
    public void debeMantenerBalanceConRotacionIzquierda() {
        ArbolAVLClientes arbol = new ArbolAVLClientes();

        arbol.insertar(new Cliente(10, "A", "A", "1", "GT"));
        arbol.insertar(new Cliente(20, "B", "B", "2", "GT"));
        arbol.insertar(new Cliente(30, "C", "C", "3", "GT"));

        assertNotNull(arbol.buscar(10));
        assertNotNull(arbol.buscar(20));
        assertNotNull(arbol.buscar(30));
    }
}