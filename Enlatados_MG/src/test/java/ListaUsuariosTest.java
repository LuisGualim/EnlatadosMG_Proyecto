import org.example.estructuras.listas.ListaUsuarios;
import org.example.entity.Usuario;
import org.junit.Test;

import static org.junit.Assert.*;

public class ListaUsuariosTest {

    @Test
    public void debeInsertarYBuscarUsuarioPorId() {
        ListaUsuarios lista = new ListaUsuarios();

        Usuario usuario = new Usuario(1, "Carlos", "Gómez", "1234");
        lista.insertar(usuario);

        Usuario encontrado = lista.buscarPorId(1);

        assertNotNull(encontrado);
        assertEquals(1, encontrado.getId());
        assertEquals("Carlos", encontrado.getNombre());
        assertEquals("Gómez", encontrado.getApellidos());
    }

    @Test
    public void debeRetornarNullCuandoUsuarioNoExiste() {
        ListaUsuarios lista = new ListaUsuarios();

        lista.insertar(new Usuario(1, "Carlos", "Gómez", "1234"));

        Usuario encontrado = lista.buscarPorId(99);

        assertNull(encontrado);
    }

    @Test
    public void debeEliminarUsuarioPorId() {
        ListaUsuarios lista = new ListaUsuarios();

        lista.insertar(new Usuario(1, "Carlos", "Gómez", "1234"));
        lista.insertar(new Usuario(2, "María", "López", "abcd"));

        boolean eliminado = lista.eliminarPorId(1);

        assertTrue(eliminado);
        assertNull(lista.buscarPorId(1));
        assertNotNull(lista.buscarPorId(2));
    }

    @Test
    public void debeRetornarFalseSiNoPuedeEliminarUsuario() {
        ListaUsuarios lista = new ListaUsuarios();

        lista.insertar(new Usuario(1, "Carlos", "Gómez", "1234"));

        boolean eliminado = lista.eliminarPorId(50);

        assertFalse(eliminado);
    }

    @Test
    public void debeEliminarUsuarioDelMedio() {
        ListaUsuarios lista = new ListaUsuarios();

        lista.insertar(new Usuario(1, "Carlos", "Gómez", "1234"));
        lista.insertar(new Usuario(2, "María", "López", "abcd"));
        lista.insertar(new Usuario(3, "Luis", "Pérez", "pass"));

        boolean eliminado = lista.eliminarPorId(2);

        assertTrue(eliminado);
        assertNull(lista.buscarPorId(2));
        assertNotNull(lista.buscarPorId(1));
        assertNotNull(lista.buscarPorId(3));
    }
}