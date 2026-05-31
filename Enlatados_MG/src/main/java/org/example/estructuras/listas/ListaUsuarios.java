package org.example.estructuras.listas;
import java.util.ArrayList;
import java.util.List;
import org.example.entity.Usuario;

public class ListaUsuarios {
    private NodoUsuario cabeza;

    public ListaUsuarios() {
        this.cabeza = null;
    }

    public void insertar(Usuario usuario) {
        NodoUsuario nuevo = new NodoUsuario(usuario);

        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }

        NodoUsuario actual = cabeza;
        while (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        }

        actual.setSiguiente(nuevo);
    }

    public Usuario buscarPorId(int id) {
        NodoUsuario actual = cabeza;

        while (actual != null) {
            if (actual.getUsuario().getId() == id) {
                return actual.getUsuario();
            }
            actual = actual.getSiguiente();
        }

        return null;
    }

    public boolean eliminarPorId(int id) {
        if (cabeza == null) {
            return false;
        }

        if (cabeza.getUsuario().getId() == id) {
            cabeza = cabeza.getSiguiente();
            return true;
        }

        NodoUsuario actual = cabeza;

        while (actual.getSiguiente() != null) {
            if (actual.getSiguiente().getUsuario().getId() == id) {
                actual.setSiguiente(actual.getSiguiente().getSiguiente());
                return true;
             }
            actual = actual.getSiguiente();
        }

        return false;
    }

    public void mostrar() {
        NodoUsuario actual = cabeza;

        while (actual != null) {
            System.out.println(actual.getUsuario());
            actual = actual.getSiguiente();
        }
    }

    public List<Usuario> obtenerTodos() {

        List<Usuario> usuarios = new ArrayList<>();

        NodoUsuario actual = cabeza;

        while (actual != null) {
            usuarios.add(actual.getUsuario());
            actual = actual.getSiguiente();
        }

        return usuarios;
    }

    public boolean modificar(int id, String nombre, String apellidos, String password) {
        Usuario usuario = buscarPorId(id);

        if (usuario == null) {
            return false;
        }

        usuario.setNombre(nombre);
        usuario.setApellidos(apellidos);
        usuario.setPassword(password);

        return true;
    }

    public Usuario validarLogin(int id, String password) {
        Usuario usuario = buscarPorId(id);

        if (usuario == null) {
            return null;
        }

        if (usuario.getPassword().equals(password)) {
            return usuario;
        }

        return null;
    }
}